# Arduino Part

## Team Information 
- **Mirislom M.** &emsp; - &emsp; Arduino, Server Configuration, Spring Backend
- **Sebastian Gondek**  &emsp; - &emsp; Spring Backend, Frontend
- **Megan Karol** &emsp; - &emsp; Database Setup, Data&AI part
- **Khalil Arinla** &emsp; - &emsp; Frontend, Spring Backend
- **Alexander Uwandu** &emsp; - &emsp; Server Configuration

**Responsibility:**
- **Responsible for this part:** Mirislom M.
- **Reviewed by:** Sebastian Gondek

---

## Installation and Configuration Instructions

1. **Install Required Libraries:**  
   Ensure the following libraries are installed in your Arduino IDE:
    - `SoftwareSerial`
    - `ArduinoJson`
    - `TinyGPS++`
    - `ESP8266WiFi`
    - `ESP8266HTTPClient`

2. **Configure Wi-Fi Credentials:**  
   Update the Wi-Fi credentials in `nodemcu_distance_gps.ino` if you are not using the KdG network:
   ```cpp
   const char* ssid = "YourWiFiSSID";
   const char* password = "YourWiFiPassword";
   ```

4. **Upload the Code:**
    - Open the respective `.ino` files in the Arduino IDE.
    - Select the correct board and port under `Tools`.
    - Click the `Upload` button.

---

## Hardware Specifications

1. **Ultrasonic Sensor:**
    - **Trigger Pin:** 9
    - **Echo Pin:** 8

2. **GPS Module:**
    - Connected to pins 4 and 3.

3. **NodeMCU Module:**
    - Communicates with the Arduino on pins 7 and 6.

4. **Buzzer:**
    - Connected to 2.

5. **Button (KY-004):**
    - Connected to 5.

---

## Libraries Used

1. **SoftwareSerial:** Provides serial communication on other digital pins of the Arduino.
2. **ArduinoJson:** Parses and generates JSON formatted data.
3. **TinyGPS++:** Processes GPS data.
4. **ESP8266WiFi:** Manages Wi-Fi connectivity for the NodeMCU.
5. **ESP8266HTTPClient:** Handles HTTP requests.

---

Feel free to contact <a href="mailto:mirislom.mirabdivakhobov@student.kdg.be">mirislom.mirabdivakhobov@student.kdg.be</a> for any issues or further clarifications.

