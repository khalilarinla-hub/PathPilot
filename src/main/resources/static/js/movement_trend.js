//
const map = L.map('map').setView([0,0], 2);
L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', { maxZoom: 19 }).addTo(map);

function loadLocations() {
    if (!gpsData || gpsData.length === 0) {
       console.log("No GPS Data ");
        return;
    }
    // clear old overlays (keep base tiles)
    map.eachLayer(l => { if (!l._url) map.removeLayer(l); });

    const latLngs = gpsData.map(p => [p.latitude, p.longitude]);
    L.polyline(latLngs, { weight: 5 }).addTo(map);
    L.marker(latLngs[0]).addTo(map).bindPopup("Start Point");
    L.marker(latLngs[latLngs.length - 1]).addTo(map).bindPopup("End Point");
    map.fitBounds(L.latLngBounds(latLngs));
}


