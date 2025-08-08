const urlParams = new URLSearchParams(window.location.search);
const receiverId = urlParams.get('receiverId');

fetch(`/api/routes/frequent/${receiverId}`)
    .then(res => res.json())
    .then(data => {
        const map = L.map('map').setView([0, 0], 2);

        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
            attribution: '© OpenStreetMap contributors'
        }).addTo(map);

        if (!data || data.length === 0) {
            alert("No frequent routes found.");
            return;
        }

        const bounds = [];

        data.forEach(route => {
            const path = route.path; // Array of [lat, lng]
            const frequency = route.frequency;

            const polyline = L.polyline(path, {
                color: getColor(frequency),
                weight: 3 + frequency,
                opacity: 0.8
            }).addTo(map);

            polyline.bindPopup(`Frequency: ${frequency}`);

            // Optional: Mark start and end
            const start = path[0];
            const end = path[path.length - 1];

            L.circleMarker(start, { radius: 4, color: 'green' }).addTo(map).bindPopup("Start");
            L.circleMarker(end, { radius: 4, color: 'red' }).addTo(map).bindPopup("End");

            bounds.push(...path);
        });

        map.fitBounds(bounds);
    })
    .catch(error => {
        console.error("Error loading frequent routes:", error);
    });

function getColor(freq) {
    if (freq >= 5) return 'darkred';
    if (freq >= 3) return 'orange';
    return 'blue';
}
