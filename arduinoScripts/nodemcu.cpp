#include <ArduinoJson.h>
#include <WiFiClient.h> // Add this include for WiFiClient
#include <ESP8266WiFi.h> // For ESP8266. Use <WiFi.h> for ESP32.
#include <ESP8266HTTPClient.h> // For ESP8266. Use <HTTPClient.h> for ESP32.

// Replace with your Wi-Fi credentials
const char* ssid = "telenet-C2ABD21";
const char* password = "Y4uBjdcjp7bz";

//192.168.0.225
// Backend URL
const String serverUrl = "http://192.168.0.225:8087/api/obstacles"; // Replace 192.168.x.x with the IP of your Java backend

void setup() {
  Serial.begin(9600);
  WiFi.begin(ssid, password); // Connect to Wi-Fi

  Serial.println("Connecting to WiFi...");
  while (WiFi.status() != WL_CONNECTED) {
    delay(1000);
    Serial.print(".");
  }
  Serial.println("\nWiFi Connected!");
}

void loop() {
  if (Serial.available()) {
    // Read incoming JSON data
    String input = Serial.readStringUntil('\n'); // Read until newline

    StaticJsonBuffer<200> jsonBuffer;
    JsonObject& data = jsonBuffer.parseObject(input);

    if (data.success()) {
      // JSON parsed successfully
      Serial.println("JSON Object Received");
      long distance = data["distance"];
      Serial.print("Received Distance: ");
      Serial.println(distance);

      // Send to backend
      sendDistanceToBackend(distance);
    } else {
      // JSON parsing failed
      Serial.println("Invalid Json Object");
    }
  }
}

void sendDistanceToBackend(long distance) {
  if (WiFi.status() == WL_CONNECTED) {
    WiFiClient client; // Create a WiFiClient instance
    HTTPClient http;

    http.begin(client, serverUrl); // Pass WiFiClient and URL to begin()
    http.addHeader("Content-Type", "application/json"); // Set the content type

    // Create JSON payload
    String payload = "{\"distance\": " + String(distance) + "}";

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


//------------------------------------


// #include <ArduinoJson.h>

// void setup() {
//   Serial.begin(9600); // Monitor output
//   Serial.println("NodeMCU Ready");
// }

// void loop() {
//   if (Serial.available()) {
//     // Read incoming JSON data
//     String input = Serial.readStringUntil('\n'); // Read until newline

//     StaticJsonBuffer<200> jsonBuffer;
//     JsonObject& data = jsonBuffer.parseObject(input);

//     if (data.success()) {
//       // JSON parsed successfully
//       Serial.println("JSON Object Received");
//       long distance = data["distance"];
//       Serial.print("Received Distance: ");
//       Serial.println(distance);
//     } else {
//       // JSON parsing failed
//       Serial.println("Invalid Json Object");
//     }
//   }
// }