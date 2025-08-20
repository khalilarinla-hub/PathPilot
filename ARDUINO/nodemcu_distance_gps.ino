#include <ArduinoJson.h>
#include <WiFiClient.h>
#include <ESP8266WiFi.h>
#include <ESP8266HTTPClient.h>


// Wi-Fi credentials
bool inKdg = false;
const char* ssid;
const char* password;
String serverUrl;

// Track last position & route info
unsigned long lastTimestamp = 0;
float lastLat = 0.0;
float lastLon = 0.0;
bool hasPrevious = false;
bool newRoute = false;
// bool emergencyTrigger = false;


// Thresholds
const unsigned long TIME_THRESHOLD_MS = 10 * 60 * 1000UL; // 10 minutes
const float DISTANCE_THRESHOLD_M = 50.0; // 50 meters


// Device serialNumber
String serialNumber = "SS-001"; // default stick


void setup() {

if(!inKdg){
ssid = "telenet-C2ABD21";
password = "Y4uBjdcjp7bz";
serverUrl = "http://192.168.0.108:8080/api/arduino";

}else{
ssid = "KdG-iDev";
password = "AdpPaDi6AyTgdVgw";
serverUrl = "http://10.134.178.166/api/arduino";
}


 Serial.begin(9600);
 WiFi.begin(ssid, password);


 Serial.println("Connecting to WiFi...");
 while (WiFi.status() != WL_CONNECTED) {
   delay(1000);
   Serial.print(".");
 }
 Serial.println("\nWiFi Connected!");
 Serial.print("ESP MAC: ");
 Serial.println(WiFi.macAddress());
 Serial.print("IP Address: ");
 Serial.println(WiFi.localIP());


 // Ask for CareReceiver selection
 Serial.println("Enter CareReceiver Serial Number (or press Enter to use default: " + serialNumber + "): ");
 unsigned long start = millis();
 while (millis() - start < 5000) { // wait max 5s
   if (Serial.available()) {
     String input = Serial.readStringUntil('\n');
     input.trim();
     if (input.length() > 0) {
       serialNumber = input;
     }
     break;
   }
 }
 Serial.println("Using SmartStick: " + serialNumber);
}


void loop() {
 if (Serial.available()) {
   String input = Serial.readStringUntil('\n');


   StaticJsonBuffer<300> jsonBuffer;
   JsonObject& data = jsonBuffer.parseObject(input);


   if (data.success()) {
     double distance = data["distance"];
     double latitude = data["latitude"];
     double longitude = data["longitude"];
     String timestamp = data["time"];   // Expecting HH:mm:ss
     String date = data["date"];        // Expecting DD/MM/YYYY
     bool emergencyTrigger = data["emergencyTrigger"] || false;


     unsigned long currentMillis = millis();


     // Detect new route
     if (!hasPrevious) {
       newRoute = true;
     } else {
       double dist = calculateDistance(latitude, longitude, lastLat, lastLon);
       unsigned long timeDiff = currentMillis - lastTimestamp;


       if (timeDiff > TIME_THRESHOLD_MS || dist > DISTANCE_THRESHOLD_M) {
         newRoute = true;
       } else {
         newRoute = false;
       }
     }


     // Combine into ISO 8601 format
     String isoTime = formatDate(date) + "T" + timestamp;


     sendDataToBackend(distance, latitude, longitude, isoTime, newRoute, emergencyTrigger);


     // Update tracking
     lastTimestamp = currentMillis;
     lastLat = latitude;
     lastLon = longitude;
     hasPrevious = true;
   } else {
     Serial.println("Invalid JSON Object");
   }
 }
}


void sendDataToBackend(double distance, double latitude, double longitude, String isoTime, bool newRoute, bool emergencyTrigger) {
 if (WiFi.status() == WL_CONNECTED) {
   WiFiClient client;
   HTTPClient http;


   http.begin(client, serverUrl);
   http.addHeader("Content-Type", "application/json");


   // Use ArduinoJson to build payload safely
   StaticJsonBuffer<300> jsonBuffer;
   JsonObject& root = jsonBuffer.createObject();


   root["latitude"] = latitude;
   root["longitude"] = longitude;
   root["time"] = isoTime;
   root["serialNumber"] = serialNumber;
   root["startFlag"] = newRoute;
   root["distance"] = distance;
   root["emergencyTrigger"] = emergencyTrigger;


   String payload;
   root.printTo(payload);


   Serial.print("JSON Payload: ");
   Serial.println(payload);


   int httpResponseCode = http.POST(payload);


   if (httpResponseCode > 0) {
     String response = http.getString();
     Serial.println("POST Success! Response: " + response);
   } else {
     Serial.print("Error on POST: ");
     Serial.println(httpResponseCode);
   }


   http.end();
 } else {
   Serial.println("WiFi not connected!");
 }
}


// Haversine formula to calculate distance in meters
double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
 const double R = 6371000.0; // Radius of Earth in meters
 double dLat = radians(lat2 - lat1);
 double dLon = radians(lon2 - lon1);
 double a = sin(dLat / 2) * sin(dLat / 2) +
            cos(radians(lat1)) * cos(radians(lat2)) *
            sin(dLon / 2) * sin(dLon / 2);
 double c = 2 * atan2(sqrt(a), sqrt(1 - a));
 return R * c;
}


     // Convert DD/MM/YYYY to YYYY-MM-DD
     String formatDate(String rawDate) {
       int firstSlash = rawDate.indexOf('/');
       int secondSlash = rawDate.indexOf('/', firstSlash + 1);


       String day = rawDate.substring(0, firstSlash);
       String month = rawDate.substring(firstSlash + 1, secondSlash);
       String year = rawDate.substring(secondSlash + 1);


       if (day.length() == 1) day = "0" + day;
       if (month.length() == 1) month = "0" + month;


       return year + "-" + month + "-" + day;
     }
