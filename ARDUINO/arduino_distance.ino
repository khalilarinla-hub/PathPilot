#include <SoftwareSerial.h>
#include <ArduinoJson.h>
#include <TinyGPS++.h>


// Ultrasonic sensor pins
#define echoPin 8
#define triggerPin 9
#define buzzerPin 2  // Buzzer pin
#define buttonPin 5  // KY-004 key switch button pin


// GPS and NodeMCU Serial pins
SoftwareSerial nodemcu(7, 6);
SoftwareSerial gpsSerial(4, 3);


TinyGPSPlus gps;


const int UTC_OFFSET = 2;


long distance;
long duration;
int buzzThreshold = 10;  // Buzzer activates if distance <= 10 cm
bool emergencyButtonPressed = false; // Track emergency button state
String lastEmergencyPressTime = "N/A";






void setup() {
 pinMode(triggerPin, OUTPUT);
 pinMode(echoPin, INPUT);
 pinMode(buzzerPin, OUTPUT);  // Initialize the buzzer pin as output
 pinMode(buttonPin, INPUT_PULLUP);  // Configure KY-004 button pin with internal pull-up
 Serial.begin(9600);
 nodemcu.begin(9600);
 gpsSerial.begin(9600);
 delay(1000);
 Serial.println("Program Started");
}


void loop() {


 // --- Ultrasonic Sensor Logic ---
 digitalWrite(triggerPin, LOW);
 delayMicroseconds(2);
 digitalWrite(triggerPin, HIGH);
 delayMicroseconds(10);
 digitalWrite(triggerPin, LOW);


 // Measure distance
 duration = pulseIn(echoPin, HIGH);
 distance = duration / 58.2; // Convert to cm


 // Check distance for buzzer activation
 if (distance <= buzzThreshold && distance > 0) { // Ensure valid range
   // Buzzer sound pattern
   for (int i = 0; i < 100; i++) {
     digitalWrite(buzzerPin, HIGH);
     delay(1);
     digitalWrite(buzzerPin, LOW);
     delay(1);
   }
   delay(50);
   for (int j = 0; j < 100; j++) {
     digitalWrite(buzzerPin, HIGH);
     delay(2);
     digitalWrite(buzzerPin, LOW);
     delay(2);
   }
 } else {
   digitalWrite(buzzerPin, LOW); // Ensure buzzer is off when out of range
 }


 // --- GPS Logic ---
 float latitude = 0.0, longitude = 0.0;
 String timestamp = "N/A";
 String date = "N/A";




 unsigned long startTime = millis();
 while (millis() - startTime < 1000) { // Allow time for GPS data acquisition
   if (gpsSerial.available() > 0) {
     char c = gpsSerial.read();
     gps.encode(c);


     if (gps.location.isUpdated()) {
       latitude = gps.location.lat();
       longitude = gps.location.lng();
     }


     if (gps.date.isUpdated()) {
       date = String(gps.date.day()) + "/" + String(gps.date.month()) + "/" + String(gps.date.year());
     }


  if (gps.time.isUpdated()) {
    int gpsHour = gps.time.hour();
    int adjustedHour = gpsHour + UTC_OFFSET;
  
  // Handle hour wrapping
  if (adjustedHour >= 24) {
    adjustedHour -= 24;
  } else if (adjustedHour < 0) {
    adjustedHour += 24;
  }

    // FIX: Ensure 2-digit formatting for hour, minute, and second
    String hourStr = (adjustedHour < 10) ? "0" + String(adjustedHour) : String(adjustedHour);
    String minuteStr = (gps.time.minute() < 10) ? "0" + String(gps.time.minute()) : String(gps.time.minute());
    String secondStr = (gps.time.second() < 10) ? "0" + String(gps.time.second()) : String(gps.time.second());
  
    timestamp = hourStr + ":" + minuteStr + ":" + secondStr;


      //  timestamp = String(hour) + ":" + String(gps.time.minute()) + ":" + String(gps.time.second());
     }
   }
 }


 // --- Check Button Press ---
 emergencyButtonPressed = (digitalRead(buttonPin) == LOW); // KY-004 button is pressed (LOW due to pull-up)
 if (emergencyButtonPressed) {
   Serial.println("Emergency button pressed! Activating buzzer...");
   // Buzzer sound pattern: 3 long beeps
   for (int i = 0; i < 3; i++) {
     tone(buzzerPin, 1000, 500); // Play a 1kHz tone for 500ms
     delay(1000); // Wait 1 second between beeps
   }


   lastEmergencyPressTime = timestamp;


 }






 // --- Prepare JSON ---
 StaticJsonBuffer<300> jsonBuffer;
 JsonObject& data = jsonBuffer.createObject();
 data["distance"] = distance;
 data["latitude"] = latitude;
 data["longitude"] = longitude;
 data["time"] = timestamp;
 data["date"] = date;
 data["emergencyTrigger"] = emergencyButtonPressed; // Add emergency button state to JSON
//   data["lastEmergencyPressTime"] = lastEmergencyPressTime;


 // Send JSON over Serial
 data.printTo(nodemcu);
 nodemcu.println(); // Add newline for delimiter


 // Debugging on Arduino Serial
 Serial.print("JSON Data: ");
 data.printTo(Serial);
 Serial.println();


 delay(2000); // Wait 2 seconds before next reading
}
