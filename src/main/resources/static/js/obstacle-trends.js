document.addEventListener("DOMContentLoaded", function () {
    const receiverIdElement = document.querySelector("input[name='receiverId']");
    const receiverId = receiverIdElement ? receiverIdElement.value : null;

    let url = "/dashboard/stats/trends";
    if (receiverId) {
        url += `?receiverId=${receiverId}`;
    }

    fetch(url) // Fetch trends data for this receiver
        .then(response => response.json())
        .then(data => {
            updateChart(data);
        })
        .catch(error => console.error("Error loading trends data:", error));
});

function updateChart(data) {
    try {
        // Sort keys based on time ranges
        const sortedKeys = Object.keys(data).sort((a, b) => {
            const [startA] = a.split("-")[0].split(":").map(Number); // Extract hour from time range
            const [startB] = b.split("-")[0].split(":").map(Number);
            return startA - startB; // Sort by hour
        });

        const sortedValues = sortedKeys.map(key => data[key]);

        const ctx = document.getElementById("obstacle-trends-chart").getContext("2d");
        new Chart(ctx, {
            type: "bar", // Change to "line" or "bar" based on your needs
            data: {
                labels: sortedKeys,
                datasets: [{
                    label: "Number of Obstacles",
                    data: sortedValues,
                    backgroundColor:"rgba(0, 0, 139, 0.6)",
                    borderColor: "rgba(75, 192, 192, 1)",
                    borderWidth: 1
                }]
            },
            options: {
                scales: {
                    x: {
                        title: {
                            display: true,
                            text: "Time Ranges"
                        }
                    },
                    y: {
                        beginAtZero: true,
                        title: {
                            display: true,
                            text: "Number of Obstacles"
                        }
                    }
                },
                plugins: {
                    legend: {
                        display: true,
                        position: 'top'
                    }
                }
            }
        });
    } catch (error) {
        console.error("Error in updateChart:", error);
    }
}
