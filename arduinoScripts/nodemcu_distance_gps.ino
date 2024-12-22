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