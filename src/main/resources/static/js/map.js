document.addEventListener("DOMContentLoaded", function () {
    // Get receiverId from URL query parameters
    const urlParams = new URLSearchParams(window.location.search);
    const receiverId = urlParams.get('receiverId');

    if (!receiverId) {
        console.error("No receiverId provided in URL");
        return;
    }

    const map = L.map('map').setView([0, 0], 2);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        maxZoom: 19
    }).addTo(map);

    let marker;

    async function fetchLocationAndUpdateMap() {
        try {
            const response = await fetch(`/api/location/latest?receiverId=${receiverId}`);

            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            const data = await response.json();

            if (data.latitude !== 0 && data.longitude !== 0) {
                const lat = data.latitude;
                const lon = data.longitude;
                const careReceiverName = data.careReceiverName;

                if (!marker) {
                    marker = L.marker([lat, lon]).addTo(map);
                } else {
                    marker.setLatLng([lat, lon]);
                }

                map.setView([lat, lon], 15);
                marker.bindPopup(`Name: ${careReceiverName}<br>Time: ${data.time}`).openPopup();
            }
        } catch (error) {
            console.error("Error fetching location data:", error);
        }
    }

    // Initial fetch
    fetchLocationAndUpdateMap();

    // Set up periodic updates
    setInterval(fetchLocationAndUpdateMap, 5000);
});