#include <SoftwareSerial.h>

// The serial connection to the GPS module
SoftwareSerial ss(4, 3);

void setup() {
  Serial.begin(9600);
  ss.begin(9600);
}

void loop() {
  if (ss.available() > 0) {
    String gpsData = "";
    while (ss.available() > 0) {
      char c = ss.read();
      gpsData += c;
    }

    // Assuming GPS sends NMEA sentences
    Serial.println(gpsData);
  }
}
