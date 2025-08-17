
from flask import Flask, jsonify, request
import pandas as pd
from sqlalchemy import create_engine, text
from scipy.stats import pearsonr

app = Flask(__name__)
DB_URL = "postgresql+psycopg2://pathuser:Strong_P@ss123@10.134.178.166:5432/pathpilot"
engine = create_engine(DB_URL)

def fetch_data_for_caregiver(caregiver_id):
    query = text("""
        SELECT o.distance, o.time
        FROM obstacle o
        JOIN smart_stick s ON o.smart_stick_id = s.id
        JOIN care_receiver cr ON s.id = cr.smart_stick_id
        WHERE cr.caregiver_id = :caregiver_id
          AND o.time IS NOT NULL
    """)
    params = {"caregiver_id": caregiver_id}

    with engine.connect() as connection:
        result = connection.execute(query, params)
        obstacle_data = pd.DataFrame(result.fetchall(), columns=result.keys())

    if not obstacle_data.empty:
        obstacle_data['time'] = pd.to_datetime(obstacle_data['time'])
        obstacle_data['hour'] = obstacle_data['time'].dt.hour
        obstacle_data['day_of_week'] = obstacle_data['time'].dt.day_name()

    return obstacle_data


@app.route('/api/correlation-analysis', methods=['GET'])
def correlation_analysis():
    caregiver_id = request.args.get('caregiverId', type=int)
    if not caregiver_id:
        return jsonify({"error": "Missing caregiverId"}), 400

    try:
        data = fetch_data_for_caregiver(caregiver_id)
    except Exception as e:
        return jsonify({"error": f"Database error: {str(e)}"}), 500

    # Handle empty dataset early
    if data.empty:
        return jsonify({
            "correlation": None,
            "p_value": None,
            "obstacle_counts": {},
            "explanation": "No obstacle data found for this caregiver."
        }), 404

    # Time of day categories
    data['time_of_day'] = pd.cut(
        data['hour'],
        bins=[-1, 5, 11, 17, 23],
        labels=['Night', 'Morning', 'Afternoon', 'Evening']
    )
    obstacle_counts = data['time_of_day'].value_counts()

    # Correlation
    hour_distance_correlation, p_value = pearsonr(data['hour'], data['distance'])

    # Explanation
    if p_value < 0.05:
        if hour_distance_correlation > 0.5:
            explanation = "Strong positive relationship — more obstacles later in the day."
        elif hour_distance_correlation > 0.3:
            explanation = "Moderate positive relationship — obstacles slightly increase later in the day."
        elif hour_distance_correlation > -0.3:
            explanation = "Weak or no significant relationship — obstacles occur randomly."
        elif hour_distance_correlation > -0.5:
            explanation = "Moderate negative relationship — fewer obstacles later in the day."
        else:
            explanation = "Strong negative relationship — most obstacles occur early in the day."
    else:
        explanation = "No statistically significant relationship between time of day and obstacles."

    result = {
        "correlation": hour_distance_correlation,
        "p_value": p_value,
        "obstacle_counts": obstacle_counts.to_dict(),
        "explanation": explanation
    }
    return jsonify(result)


@app.route('/api/obstacle-report', methods=['GET'])
def obstacle_report():
    caregiver_id = request.args.get('caregiverId', type=int)
    if not caregiver_id:
        return jsonify({"error": "Missing caregiverId"}), 400

    try:
        data = fetch_data_for_caregiver(caregiver_id)
    except Exception as e:
        return jsonify({"error": f"Database error: {str(e)}"}), 500

    if data.empty:
        return jsonify({
            "hourly_counts": {},
            "daily_counts": {},
            "peak_hour": None,
            "peak_day": None,
            "recommendation": "No obstacle data found for this caregiver."
        }), 404

    hourly_counts = data.groupby('hour').size()
    peak_hour = hourly_counts.idxmax()
    peak_hour_count = hourly_counts.max()

    # Define the proper order of weekdays
    weekdays_order = ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday']

    # Ensure day_of_week is categorical with the right order
    data['day_of_week'] = pd.Categorical(data['day_of_week'], categories=weekdays_order, ordered=True)

    daily_counts = data.groupby('day_of_week').size().reindex(weekdays_order, fill_value=0)

    peak_day = daily_counts.idxmax()
    peak_day_count = daily_counts.max()

    report = {
        "hourly_counts": hourly_counts.to_dict(),
        "daily_counts": daily_counts.to_dict(),
        "peak_hour": {
            "hour": int(peak_hour),
            "count": int(peak_hour_count)
        },
        "peak_day": {
            "day": peak_day,
            "count": int(peak_day_count)
        },
        "recommendation": f"Avoid traveling during peak hours ({peak_hour}:00) on {peak_day}s if possible."
    }
    return jsonify(report)

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5001)
