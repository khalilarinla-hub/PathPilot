// Store chart instances
const charts = {
    hourlyChart: null,
    dailyChart: null,
    obstacleChart: null
};
document.addEventListener('DOMContentLoaded', () => {
    const caregiverId = document.querySelector("input[name='caregiverId']").value;
    if (caregiverId) {
        loadData(caregiverId);
    } else {
        showError("Caregiver ID is missing");
    }
});

async function loadData(caregiverId) {
    try {
        showLoading(true);
        clearError();

        // Clear existing charts
        Object.values(charts).forEach(chart => {
            if (chart) chart.destroy();
        });

        // Fetch data in parallel
        const [obstacleReport, correlationAnalysis] = await Promise.all([
            fetchData(`/api/obstacle-analysis/report?caregiverId=${caregiverId}`),
            fetchData(`/api/obstacle-analysis/correlation?caregiverId=${caregiverId}`)
        ]);

        updateUI(obstacleReport, correlationAnalysis);
    } catch (error) {
        showError("Failed to load data. Please try again later.");
        console.error("Error loading data:", error);
    } finally {
        showLoading(false);
    }
}

async function fetchData(url) {
    const response = await fetch(url);
    if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
    }
    return await response.json();
}

function updateUI(obstacleReport, correlationAnalysis) {
    // Update text content
    updateTextContent("peakHour",
        `${obstacleReport.peak_hour?.hour ?? 'N/A'}:00 (${obstacleReport.peak_hour?.count ?? 0} obstacles)`);
    updateTextContent("peakDay",
        `${obstacleReport.peak_day?.day ?? 'N/A'} (${obstacleReport.peak_day?.count ?? 0} obstacles)`);
    updateTextContent("recommendation", obstacleReport.recommendation || "No recommendation available");

    updateTextContent("correlation",
        correlationAnalysis.correlation !== null ? correlationAnalysis.correlation.toFixed(3) : "N/A");
    updateTextContent("pValue",
        correlationAnalysis.p_value !== null ? correlationAnalysis.p_value.toExponential(3) : "N/A");
    updateTextContent("explanation", correlationAnalysis.explanation || "No analysis available");

    // Update charts
    updateChart('hourlyChart', {
        type: 'line',
        label: 'Obstacles by Hour',
        data: obstacleReport.hourly_counts || {},
        borderColor: 'rgba(75, 192, 192, 1)',
        backgroundColor: 'rgba(75, 192, 192, 0.2)',
        fill: true
    });

    updateChart('dailyChart', {
        type: 'bar',
        label: 'Obstacles by Day',
        data: obstacleReport.daily_counts || {},
        backgroundColor: 'rgba(153, 102, 255, 0.6)',
        borderColor: 'rgba(153, 102, 255, 1)'
    });

    updateChart('obstacleChart', {
        type: 'bar',
        label: 'Obstacles by Time of Day',
        data: correlationAnalysis.obstacle_counts || {},
        backgroundColor: 'rgba(75, 192, 192, 0.6)',
        borderColor: 'rgba(75, 192, 192, 1)'
    });
}

function updateTextContent(elementId, text) {
    const element = document.getElementById(elementId);
    if (element) element.textContent = text;
}

function updateChart(canvasId, config) {
    const ctx = document.getElementById(canvasId)?.getContext('2d');
    if (!ctx) return;

    // Destroy existing chart
    if (charts[canvasId]) {
        charts[canvasId].destroy();
    }

    charts[canvasId] = new Chart(ctx, {
        type: config.type,
        data: {
            labels: Object.keys(config.data),
            datasets: [{
                label: config.label,
                data: Object.values(config.data),
                backgroundColor: config.backgroundColor,
                borderColor: config.borderColor,
                borderWidth: 1,
                fill: config.fill !== undefined ? config.fill : true
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: {
                    position: 'top',
                },
                tooltip: {
                    mode: 'index',
                    intersect: false
                }
            },
            scales: {
                y: {
                    beginAtZero: true,
                    ticks: {
                        precision: 0
                    }
                }
            }
        }
    });
}

function showLoading(show) {
    const loadingElement = document.getElementById('loading');
    if (loadingElement) loadingElement.style.display = show ? 'flex' : 'none';
}

function showError(message) {
    const errorElement = document.getElementById('errorAlert');
    if (errorElement) {
        errorElement.textContent = message;
        errorElement.style.display = 'block';
    }
}

function clearError() {
    const errorElement = document.getElementById('errorAlert');
    if (errorElement) errorElement.style.display = 'none';
}