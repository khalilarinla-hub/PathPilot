const urlParams = new URLSearchParams(window.location.search);
const receiverId = urlParams.get('receiverId');


fetch(`/api/heatmap-data?receiverId=${receiverId}`)
    .then(response => response.json())
    .then(data => {
        var latitudeData = data.latitudeData;
        var longitudeData = data.longitudeData;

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

        if (heatData.length > 0) {
            if (L.heatLayer) {
                L.heatLayer(heatData, { radius: 25 }).addTo(map);
                map.fitBounds(bounds);
            } else {
                console.error("error");
            }
        } else {
            console.warn("no data");
        }
    })
    .catch(error => console.error('error', error));
