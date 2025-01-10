from flask import Flask, jsonify
import pandas as pd
from scipy.stats import pearsonr
from sqlalchemy import create_engine


app = Flask(__name__)
DB_URL = "postgresql+psycopg2://postgres:Student_1234@localhost:5432/pathpilot"
engine = create_engine(DB_URL)

def fetch_data():
    query = "SELECT o.distance,o.time FROM obstacle o;"
    obstacle_data = pd.read_sql_query(query, engine)
    obstacle_data['time'] = pd.to_datetime(obstacle_data['time'])
    obstacle_data['hour'] = obstacle_data['time'].dt.hour
    obstacle_data['day_of_week'] = obstacle_data['time'].dt.day_name()
    return obstacle_data

#Heat Map Pattern
# @app.route('/api/heatmap-data', methods=['GET'])
# def get_heatmap_data():
#     query = """
#         SELECT
#             EXTRACT(HOUR FROM time) AS hour,
#             TO_CHAR(time, 'Day') AS day_of_week,
#             COUNT(*) AS obstacle_count
#         FROM obstacle
#         GROUP BY hour, day_of_week
#         ORDER BY day_of_week, hour;
#         """
#     results = db.engine.execute(query).fetchall()
#     heatmap_data = [
#         {"hour": int(row[0]), "day_of_week": row[1].strip(), "obstacle_count": row[2]}
#         for row in results
#     ]
#     return jsonify(heatmap_data)
@app.route('/api/correlation-analysis', methods=['GET'])
def correlation_analysis():
    results = fetch_data()
    data = pd.DataFrame(results, columns=['distance','time'])

    # Convert time to datetime and categorize
    data['time'] = pd.to_datetime(data['time'])
    data['hour'] = data['time'].dt.hour
    data['time_of_day'] = pd.cut(
        data['hour'],
        bins=[-1, 5, 11, 17, 23],
        labels=['Night', 'Morning', 'Afternoon', 'Evening']
    )
    # Calculate obstacles counts with hour of the day
    obstacle_counts = data['time_of_day'].value_counts()

    # Correlate obstacle counts with hour of the day
    hour_distance_correlation, p_value = pearsonr(data['hour'], data['distance'])

    # Dynamically generate user-friendly explanation
    if p_value < 0.05:  # Statistically significant
        if hour_distance_correlation > 0.5:
            explanation = (
                "There is a strong positive relationship between the time of day and the number of obstacles. "
                "This means obstacles tend to increase as the day progresses. Be cautious during afternoons and evenings."
            )
        elif hour_distance_correlation > 0.3:
            explanation = (
                "There is a moderate positive relationship between the time of day and the number of obstacles. "
                "This suggests a tendency for obstacles to increase during later periods of the day."
            )
        elif hour_distance_correlation > -0.3:
            explanation = (
                "There is a weak or no significant relationship between the time of day and the number of obstacles. "
                "Obstacles occur randomly throughout the day."
            )
        elif hour_distance_correlation > -0.5:
            explanation = (
                "There is a moderate negative relationship between the time of day and the number of obstacles. "
                "This suggests obstacles tend to decrease as the day progresses."
            )
        else:
            explanation = (
                "There is a strong negative relationship between the time of day and the number of obstacles. "
                "This means obstacles are more frequent in the early parts of the day and less frequent later."
            )
    else:
        explanation = (
            "The correlation is not statistically significant, meaning no reliable relationship exists between "
            "the time of day and the number of obstacles detected. You should preferably rely on the obstacle report to have better insights."
        )

    result = {
        "correlation" : hour_distance_correlation,
        "p_value" : p_value,
        "obstacle_counts" : obstacle_counts.to_dict(),
        "explanation" : explanation
    }
    return jsonify(result)

@app.route('/api/obstacle-report', methods=['GET'])
def obstacle_report():
    results = fetch_data()
    data = pd.DataFrame(results, columns=['distance','time'])

    # Process data
    data['time'] = pd.to_datetime(data['time'])
    data['hour'] = data['time'].dt.hour
    data['day_of_week'] = data['time'].dt.day_name()

    # Calculate obstacle counts by hour
    hourly_counts = data.groupby('hour').size()
    peak_hour = hourly_counts.idxmax()
    peak_hour_count = hourly_counts.max()

    # Calculate obstacle counts by day
    daily_counts = data.groupby('day_of_week').size()
    peak_day = daily_counts.idxmax()
    peak_day_count = daily_counts.max()

    # Insights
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
    app.run(debug=True)