#define echoPin 7       // Echo input pin
#define triggerPin 8    // Trigger output pin
#define buzzerPin 4     // Buzzer pin

// Required variables
int maximumRange = 300; 
int minimumRange = 2; 
long distance;
long duration;
int buzzThreshold = 10;  // Buzzer activates if distance is <= 50 cm

int buzzer = 4; // set the buzzer control digital IO pin

void setup() {
  pinMode(triggerPin, OUTPUT);
  pinMode(echoPin, INPUT);
  pinMode(buzzerPin, OUTPUT);  // Initialize the buzzer pin as output
  Serial.begin(9600);
  Serial.println("KY-050 Distance measurement");
}

void loop() {
  // Start distance measurement using the 10us trigger signal
  digitalWrite(triggerPin, LOW);  // Ensure the trigger is LOW initially
  delayMicroseconds(2);  
  digitalWrite(triggerPin, HIGH);  // Send a 10us pulse to trigger the sensor
  delayMicroseconds(10); 
  digitalWrite(triggerPin, LOW);

  // Measure the duration the echo pin stays HIGH
  duration = pulseIn(echoPin, HIGH);

  // Calculate the distance (in cm) using the duration
  distance = duration / 58.2;

  // Check if the measured distance is within the sensor's range
  if (distance >= maximumRange || distance <= minimumRange) {
    // If out of range, print error message
    Serial.println("---");
    digitalWrite(buzzerPin, LOW);  // Ensure the buzzer is off if out of range
  }  
  else {
    // Print the measured distance to the serial output
    // Serial.println("The distance is: ");
    Serial.println(distance);
    // Serial.print(" cm");
    // Serial.println("-----------------------------------");

    // Check if the distance is within the buzzer threshold
    if (distance <= buzzThreshold) {
      // If distance is less than or equal to 50 cm, activate the buzzer

    for (int i = 0; i < 100; i++) {  // make a sound
		digitalWrite(buzzer, HIGH); // send high signal to buzzer 
		delay(1); // delay 1ms
		digitalWrite(buzzer, LOW); // send low signal to buzzer
		delay(1);
}
	delay(50);
	for (int j = 0; j < 100; j++) { //make another sound
		digitalWrite(buzzer, HIGH);
		delay(2); // delay 2ms
		digitalWrite(buzzer, LOW);
		delay(2);
	}

      // digitalWrite(buzzerPin, HIGH);
    } 
    else {
      // Otherwise, ensure the buzzer is off
      digitalWrite(buzzerPin, LOW);
    }
  }

  // Pause between measurements
  delay(1000);
}




// void loop() {
	// for (int i = 0; i < 100; i++) {  // make a sound
	// 	digitalWrite(buzzer, HIGH); // send high signal to buzzer 
	// 	delay(1); // delay 1ms
	// 	digitalWrite(buzzer, LOW); // send low signal to buzzer
	// 	delay(1);
	// }
	// delay(50);
	// for (int j = 0; j < 100; j++) { //make another sound
	// 	digitalWrite(buzzer, HIGH);
	// 	delay(2); // delay 2ms
	// 	digitalWrite(buzzer, LOW);
	// 	delay(2);
	// }
// 	delay(500);
// }