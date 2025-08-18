#include <ArduinoJson.h>
#include <WiFiClient.h>
#include <ESP8266WiFi.h>
#include <ESP8266HTTPClient.h>

// Replace with your Wi-Fi credentials
const char* ssid = "nomad";
const char* password = "poze1234";

// Backend URL
const String serverUrl = "http://192.168.69.218:8087/api/arduino"; // Replace with your backend's IP and port

void setup() {
  Serial.begin(9600);
  WiFi.begin(ssid, password); // Connect to Wi-Fi

  Serial.println("Connecting to WiFi...");
  while (WiFi.status() != WL_CONNECTED) {
    delay(1000);
    Serial.print(".-");
  }
  Serial.println("\nWiFi Connected!");
}

void loop() {
  if (Serial.available()) {
    // Read incoming JSON data
    String input = Serial.readStringUntil('\n'); // Read until newline

    StaticJsonBuffer<300> jsonBuffer; // Updated size to accommodate additional fields
    JsonObject& data = jsonBuffer.parseObject(input);

    if (data.success()) {
      // JSON parsed successfully
      Serial.println("JSON Object Received");
      long distance = data["distance"];
      float latitude = data["latitude"];
      float longitude = data["longitude"];
      String timestamp = data["time"];
      String date = data["date"]; // Add this to read the date

      bool emButton = data["emButton"]; // Read emergency button state

      // Send to backend
      sendDataToBackend(distance, latitude, longitude, timestamp, date, emButton);
    } else {
      // JSON parsing failed
      Serial.println("Invalid Json Object");
    }
  }
}

void sendDataToBackend(long distance, float latitude, float longitude, String timestamp, String date, bool emButton) {
  if (WiFi.status() == WL_CONNECTED) {
    WiFiClient client; // Create a WiFiClient instance
    HTTPClient http;

    http.begin(client, serverUrl); // Pass WiFiClient and URL to begin()
    http.addHeader("Content-Type", "application/json"); // Set the content type

    // Create JSON payload
    String payload = "{";
    payload += "\"distance\": " + String(distance) + ", ";
    payload += "\"latitude\": " + String(latitude, 6) + ", ";
    payload += "\"longitude\": " + String(longitude, 6) + ", ";
    payload += "\"timestamp\": \"" + timestamp + "\", ";
    payload += "\"date\": \"" + date + "\", ";
    payload += "\"emButton\": " + String(emButton ? "true" : "false");
    payload += "}";

    // Debugging the JSON payload
    Serial.print("JSON Payload: ");
    Serial.println(payload);

    // Send HTTP POST request
    int httpResponseCode = http.POST(payload);

    // Print response
    if (httpResponseCode > 0) {
      String response = http.getString();
      Serial.println("POST Success! Response: " + response);
    } else {
      Serial.print("Error on POST: ");
      Serial.println(httpResponseCode);
    }

    http.end(); // Free resources
  } else {
    Serial.println("WiFi not connected!");
  }
}

/*
#include <ArduinoJson.h>
#include <WiFiClient.h>
#include <ESP8266WiFi.h>
#include <ESP8266HTTPClient.h>

// Replace with your Wi-Fi credentials
const char* ssid = "nomad";
const char* password = "poze1234";

const String serverUrl = "http://192.168.69.218:8087/api/arduino";

// Track last position & route info
unsigned long lastTimestamp = 0;
float lastLat = 0.0;
float lastLon = 0.0;
bool hasPrevious = false;
bool newRoute = false;

// Thresholds
const unsigned long TIME_THRESHOLD_MS = 10 * 60 * 1000UL; // 10 minutes
const float DISTANCE_THRESHOLD_M = 50.0; // 50 meters

// Simulate different users
String serialNumber = "STICK001"; // default stick

void setup() {
  Serial.begin(9600);
  WiFi.begin(ssid, password);

  Serial.println("Connecting to WiFi...");
  while (WiFi.status() != WL_CONNECTED) {
    delay(1000);
    Serial.print(".");
  }
  Serial.println("\nWiFi Connected!");

  // Ask for CareReceiver selection
  Serial.println("Enter CareReceiver Serial Number (e.g., STICK001, STICK002): ");
  while (!Serial.available()) {
    delay(100);
  }
  serialNumber = Serial.readStringUntil('\n');
  serialNumber.trim();
  Serial.println("Using SmartStick: " + serialNumber);
}

void loop() {
  if (Serial.available()) {
    String input = Serial.readStringUntil('\n');

    StaticJsonBuffer<300> jsonBuffer;
    JsonObject& data = jsonBuffer.parseObject(input);

    if (data.success()) {
      long distance = data["distance"];
      float latitude = data["latitude"];
      float longitude = data["longitude"];
      String timestamp = data["time"];
      String date = data["date"];
      bool emButton = data["emButton"];

      unsigned long currentMillis = millis();

      // Detect new route
      if (!hasPrevious) {
        newRoute = true;
      } else {
        float dist = calculateDistance(latitude, longitude, lastLat, lastLon);
        unsigned long timeDiff = currentMillis - lastTimestamp;

        if (timeDiff > TIME_THRESHOLD_MS || dist > DISTANCE_THRESHOLD_M) {
          newRoute = true;
        } else {
          newRoute = false;
        }
      }

      sendDataToBackend(distance, latitude, longitude, timestamp, date, emButton, newRoute);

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

void sendDataToBackend(long distance, float latitude, float longitude, String timestamp, String date, bool emButton, bool newRoute) {
  if (WiFi.status() == WL_CONNECTED) {
    WiFiClient client;
    HTTPClient http;

    http.begin(client, serverUrl);
    http.addHeader("Content-Type", "application/json");

    // Build payload including serialNumber
    String payload = "{";
    payload += "\"serialNumber\": \"" + serialNumber + "\", ";
    payload += "\"distance\": " + String(distance) + ", ";
    payload += "\"latitude\": " + String(latitude, 6) + ", ";
    payload += "\"longitude\": " + String(longitude, 6) + ", ";
    payload += "\"timestamp\": \"" + timestamp + "\", ";
    payload += "\"date\": \"" + date + "\", ";
    payload += "\"emButton\": " + String(emButton ? "true" : "false") + ", ";
    payload += "\"start\": " + String(newRoute ? "true" : "false");
    payload += "}";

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
float calculateDistance(float lat1, float lon1, float lat2, float lon2) {
  const float R = 6371000.0; // Radius of Earth in meters
  float dLat = radians(lat2 - lat1);
  float dLon = radians(lon2 - lon1);
  float a = sin(dLat / 2) * sin(dLat / 2) +
            cos(radians(lat1)) * cos(radians(lat2)) *
            sin(dLon / 2) * sin(dLon / 2);
  float c = 2 * atan2(sqrt(a), sqrt(1 - a));
  return R * c;
}

 */
