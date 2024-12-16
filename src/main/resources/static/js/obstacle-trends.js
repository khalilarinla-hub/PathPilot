let trendsChart;

async function fetchObstacleTrends() {
    const date = document.getElementById('trend-date').value;
    if (!date) return; // Do nothing if no date is selected

    try {
        const response = await fetch(`/dashboard/stats/trends?date=${date}`);
        const data = await response.json();

        updateChart(data);
    } catch (error) {
        console.error('Error fetching obstacle trends:', error);
    }
}


function updateChart(data) {
    console.log("Updating chart with data:", data); // Debugging log

    // Sort labels in chronological order
    const sortedKeys = Object.keys(data).sort((a, b) => {
        const [startA] = a.split('-'); // Get the start time (e.g., "00:00")
        const [startB] = b.split('-');
        return startA.localeCompare(startB); // Compare times as strings
    });

    const sortedValues = sortedKeys.map(key => data[key]); // Map sorted keys to their values

    if (trendsChart) {
        trendsChart.data.labels = sortedKeys;
        trendsChart.data.datasets[0].data = sortedValues;
        trendsChart.update();
    } else {
        const ctx = document.getElementById("obstacle-trends-chart").getContext("2d");
        trendsChart = new Chart(ctx, {
            type: "bar",
            data: {
                labels: sortedKeys,
                datasets: [{
                    label: "Number of Obstacles",
                    data: sortedValues,
                    backgroundColor: "rgba(255,0,0,0.6)",
                    borderColor: "rgba(75, 192, 192, 1)",
                    borderWidth: 1
                }]
            },
            options: {
                scales: {
                    y: { beginAtZero: true }
                }
            }
        });
    }
}

