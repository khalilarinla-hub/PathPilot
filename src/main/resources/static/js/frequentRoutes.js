document.addEventListener("DOMContentLoaded", function () {
    // Initialize the map
    const map = L.map("map").setView([51.505, -0.09], 13); // Set default location

    // Add a tile layer (map appearance)
    L.tileLayer("https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png", {
        maxZoom: 19,
    }).addTo(map);
    fetch("/api/routes")
        .then(response => response.json())
        .then(routes => {
            routes.forEach(route => {
                // Create a polyline for each route
                const polyline = L.polyline([
                    [route.startLatitude, route.startLongitude],
                    [route.endLatitude, route.endLongitude]
                ], { color: 'blue' ,weight: 5,smoothFactor: 1}).addTo(map);

                // Fit map to the polyline
                map.fitBounds(polyline.getBounds());

                // Add a popup for route frequency
                polyline.bindPopup(`Frequency: ${route.frequency}`);

                // Add a marker at the start of the route
                const startMarker = L.marker([route.startLatitude, route.startLongitude])
                    .addTo(map)
                    .bindPopup("Start Point");

                // Add a marker at the end of the route
                const endMarker = L.marker([route.endLatitude, route.endLongitude])
                    .addTo(map)
                    .bindPopup("End Point");
            });
        })
        .catch(err => console.error("Failed to fetch routes:", err));
});
