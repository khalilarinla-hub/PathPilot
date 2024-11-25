#include <TinyGPS++.h>
#include <SoftwareSerial.h>

TinyGPSPlus gps;
SoftwareSerial gpsSerial(4, 3);

const int UTC_OFFSET = 1;

void setup() {
  Serial.begin(9600);
  gpsSerial.begin(9600);
}

void loop() {
  while (gpsSerial.available() > 0) {
    if (gps.encode(gpsSerial.read())) {
      if (gps.location.isUpdated()) {
        float latitude = gps.location.lat();
        float longitude = gps.location.lng();
        if (gps.time.isUpdated()) {
          int hour = gps.time.hour() + UTC_OFFSET;
          if (hour >= 24) hour -= 24;
          if (hour < 0) hour += 24;

          String timestamp = String(hour) + ":" + String(gps.time.minute()) + ":" + String(gps.time.second());
          Serial.print(latitude, 6);
          Serial.print(",");
          Serial.print(longitude, 6);
          Serial.print(",");
          Serial.println(timestamp);
        }
      }
    }
  }
}
