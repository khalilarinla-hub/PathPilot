// Initialize the map
const map = L.map('map').setView([51.505, -0.09], 13); // Default center and zoom level

// Add a tile layer (you can replace this URL with other map providers like OpenStreetMap, Mapbox, etc.)
L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    maxZoom: 19,
}).addTo(map);

// Function to fetch and visualize GPS locations
function loadLocations() {
    const date = document.getElementById('date').value; // Get selected date
    if (!date) {
        alert("Please select a date!");
        return;
    }

    fetch(`/movement-trends/${date}`)
        .then(response => response.json())
        .then(data => {
            // Clear existing map layers
            map.eachLayer(layer => {
                if (!layer._url) map.removeLayer(layer); // Don't remove the base tile layer
            });

            // Add tile layer back
            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                maxZoom: 19,
            }).addTo(map);

            // Prepare polyline points
            const latLngs = data.map(location => [location.latitude, location.longitude]);

            // Create gradient polyline
            const gradient = L.polyline(latLngs, {
                color: 'red',
                weight: 5,
                opacity: 0.7,
                smoothFactor: 1
            }).addTo(map);

            // Add markers for start and end
            L.marker(latLngs[0]).addTo(map).bindPopup("Start Point");
            L.marker(latLngs[latLngs.length - 1]).addTo(map).bindPopup("End Point");

            // Fit map bounds to the polyline
            if (latLngs.length > 0) {
                const bounds = L.latLngBounds(latLngs);
                map.fitBounds(bounds);
            }
        })
        .catch(error => {
            console.error("Error fetching GPS data:", error);
            alert("Failed to load GPS data for the selected date.");
        });
            // Loop through GPS data and add markers/polylines
/*            const latLngs = [];
            data.forEach(location => {
                const latLng = [location.latitude, location.longitude];
                latLngs.push(latLng);

                // Add a marker for each location
                L.marker(latLng)
                    .addTo(map)
                    .bindPopup(`<strong>Time:</strong> ${location.time}`)
                    .openPopup();
            });*/

            // Fit map bounds to the markers
/*            if (latLngs.length > 0) {
                const bounds = L.latLngBounds(latLngs);
                map.fitBounds(bounds);

                // Add a polyline to connect the points
                L.polyline(latLngs, { color: 'blue' }).addTo(map);
            }*/

}
