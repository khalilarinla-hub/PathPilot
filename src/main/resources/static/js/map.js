document.addEventListener("DOMContentLoaded", function () {
    const map = L.map('map').setView([0, 0], 2);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        maxZoom: 19
    }).addTo(map);

    let marker;

    async function fetchLocationAndUpdateMap() {
        try {
            const response = await fetch(`/api/location/latest?receiverId=${receiverId}`);

            const data = await response.json();

            if (data.latitude !== 0 && data.longitude !== 0) {
                const lat = data.latitude;
                const lon = data.longitude;

                if (!marker) {
                    marker = L.marker([lat, lon]).addTo(map);
                } else {
                    marker.setLatLng([lat, lon]);
                }

                map.setView([lat, lon], 15);
                marker.bindPopup(`Lat: ${lat}, Lon: ${lon}, Time: ${data.time}`).openPopup();
            }
        } catch (error) {
            console.error("Error fetching location data:", error);
        }
    }

    setInterval(fetchLocationAndUpdateMap, 5000);
});
