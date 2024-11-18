#include <TinyGPS++.h>
#include <SoftwareSerial.h>

// global
TinyGPSPlus gps; // gps object
SoftwareSerial gpsSerial(4, 3); // RX=4, TX=3

const int UTC_OFFSET = 1; // time zone

void setup() {
  Serial.begin(9600); // debug
  gpsSerial.begin(9600);
}

void loop() {
  while (gpsSerial.available() > 0) {
    if (gps.encode(gpsSerial.read())) { // data to tinygps
      if (gps.location.isUpdated()) {
        float latitude = gps.location.lat();
        float longitude = gps.location.lng();
        Serial.print("latitude : ");
        Serial.print(latitude, 6);
        Serial.print(", longitude : ");
        Serial.print(longitude, 6);

        // timezone adjust
        if (gps.time.isUpdated()) {
          int hour = gps.time.hour() + UTC_OFFSET;

          //handle hour overflow
          if (hour >= 24) hour -= 24; // If hour goes beyond 23, reset to 0
          if (hour < 0) hour += 24;   // If hour goes below 0, reset to 23

          Serial.print(", Time (Local): ");
          if (hour < 10) Serial.print('0');
          Serial.print(hour);
          Serial.print(':');
          if (gps.time.minute() < 10) Serial.print('0');
          Serial.print(gps.time.minute());
          Serial.print(':');
          if (gps.time.second() < 10) Serial.print('0');
          Serial.print(gps.time.second());
          Serial.println();
        }
      }
    }
  }
}
