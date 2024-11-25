#include <SoftwareSerial.h>
#include <ArduinoJson.h>

SoftwareSerial nodemcu(5, 6);

#define echoPin 7       // Echo input pin
#define triggerPin 8    // Trigger output pin

long distance;
long duration;

void setup() {
  pinMode(triggerPin, OUTPUT);
  pinMode(echoPin, INPUT);
  Serial.begin(9600);
  nodemcu.begin(9600);
  delay(1000);
  Serial.println("Program Started");
}

void loop() {
  // Trigger ultrasonic sensor
  digitalWrite(triggerPin, LOW);
  delayMicroseconds(2);  
  digitalWrite(triggerPin, HIGH);
  delayMicroseconds(10); 
  digitalWrite(triggerPin, LOW);

  // Read echo time
  duration = pulseIn(echoPin, HIGH);
  distance = duration / 58.2;

  // Prepare JSON data
  StaticJsonBuffer<200> jsonBuffer;
  JsonObject& data = jsonBuffer.createObject();
  data["distance"] = distance;

  // Send JSON over Serial
  data.printTo(nodemcu);
  nodemcu.println(); // Add newline for delimiter
  jsonBuffer.clear();

  // Debug on Arduino serial
  Serial.print("Distance: ");
  Serial.println(distance);

  delay(2000); // Pause for 2 seconds
}



// #include <SoftwareSerial.h>
// #include <ArduinoJson.h>

// SoftwareSerial nodemcu(6, 5);


// #define echoPin 7     // Echo input pin
// #define triggerPin 8  // Trigger output pin

// // Required variables
// int maximumRange = 300;
// int minimumRange = 2;
// long distance;
// long duration;
// int buzzThreshold = 10;  // Buzzer activates if distance is <= 50 cm

// int buzzer = 4;  // set the buzzer control digital IO pin

// void setup() {
//   pinMode(triggerPin, OUTPUT);
//   pinMode(echoPin, INPUT);
//   Serial.begin(9600);
//   nodemcu.begin(9600);
//   delay(1000);
//   Serial.println("Program Started");
// }

// void loop() {

//   // Start distance measurement using the 10us trigger signal
//   digitalWrite(triggerPin, LOW);  // Ensure the trigger is LOW initially
//   delayMicroseconds(2);
//   digitalWrite(triggerPin, HIGH);  // Send a 10us pulse to trigger the sensor
//   delayMicroseconds(10);
//   digitalWrite(triggerPin, LOW);

//   // Measure the duration the echo pin stays HIGH
//   duration = pulseIn(echoPin, HIGH);

//   // Calculate the distance (in cm) using the duration
//   distance = duration / 58.2;


//   StaticJsonBuffer<1000> jsonBuffer;
//   JsonObject& data = jsonBuffer.createObject();

//   data["distance"] = distance;

//   data.printTo(nodemcu);
//   jsonBuffer.clear();

//   // Check if the measured distance is within the sensor's range
//   if (distance >= maximumRange || distance <= minimumRange) {
//     // If out of range, print error message
//     Serial.println("---");
//   } else {
//     // Print the measured distance to the serial output
//     // Serial.println("The distance is: ");
//     Serial.println(distance);
//     // Serial.print(" cm");
//     // Serial.println("-----------------------------------");
//   }
//   // Pause between measurements
//   delay(2000);
// }
