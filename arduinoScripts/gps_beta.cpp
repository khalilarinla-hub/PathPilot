#include <TinyGPS++.h>
#include <SoftwareSerial.h>

// setup
TinyGPSPlus gps;
SoftwareSerial gpsSerial(4, 3); // pins

void setup() {
  Serial.begin(9600); // debug
  gpsSerial.begin(9600);
}

void loop() {
  while (gpsSerial.available() > 0) {
    if (gps.encode(gpsSerial.read())) {
      if (gps.location.isUpdated()) {
        float latitude = gps.location.lat();
        float longitude = gps.location.lng();
        Serial.print("Lat: ");
        Serial.print(latitude, 6);
        Serial.print(", Lon: ");
        Serial.println(longitude, 6);


      }
    }
  }
}
