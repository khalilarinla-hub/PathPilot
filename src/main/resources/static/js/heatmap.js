var latitudeData = /*[[${latitudeData}]]*/ [];
var longitudeData = /*[[${longitudeData}]]*/ [];

console.log("Latitude Data: ", latitudeData);
console.log("Longitude Data: ", longitudeData);

var heatData = [];
var bounds = new L.LatLngBounds();
for (var i = 0; i < latitudeData.length; i++) {
    var latLng = [latitudeData[i], longitudeData[i]];
    heatData.push(latLng);
    bounds.extend(latLng);
}

console.log("Heat Data: ", heatData);

var map = L.map('map').setView([0, 0], 2);
L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    attribution: '&copy; OpenStreetMap contributors'
}).addTo(map);

if (L.heatLayer) {
    L.heatLayer(heatData, { radius: 25 }).addTo(map);
    map.fitBounds(bounds);
} else {
    console.error("error");
}
