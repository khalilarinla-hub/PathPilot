# Project Name: PathPilot

## Team Info
### Team 16 Members
- **Mirislom M.** &emsp; - &emsp; Arduino, Server Configuration, Spring Backend
- **Sebastian Gondek**  &emsp; - &emsp; Spring Backend, Frontend
- **Megan Karol** &emsp; - &emsp; Database Setup, Data&AI part
- **Khalil Arinla** &emsp; - &emsp; Frontend, Spring Backend, Data&AI part
- **Alexander Uwandu** &emsp; - &emsp; Server Configuration, Frontend

## Overview
**PathPilot** aims to help the blind people and their caregiver by enhancing the traditional white cane with integrating smart technologies to provide real-time GPS tracking, obstacle detection, and environmental awareness.
The system leverages Arduino for sensor data collection and a Spring Boot application for data processing, caregiver interaction, and system management.
This combination ensures a robust, scalable, and caregiver-friendly solution to aid visually impaired individuals in their daily mobility.

## Installation and Configuration
### Running the Project
1. Clone the Repository:
   - Clone this repository to your local machine. <br>
   ``git clone https://gitlab.com/kdg-ti/integration-2.1/24-25/team-16/pathpilot.git``

2. Database Configuration:
   - Make sure that in `application.properties` file, the data source is set to ``10.134.178.166:5432/pathpilot`` which is our database server.  

3. Build and Run:
    - Build and run the application with ``./gradlew bootRun``

4. Access the Application:
    - Once the application is running, access it through your web browser at: `http://localhost:8087`


## Dependencies
### Extra Libraries Used
- Leaflet Interactive Maps is used in order to display any GPS related data we gather from Arduino.

## Data Flow
### Arduino
We gather the data from sensors (GPS module, Ultrasonic Sensor, Emergency Button) connected to an Arduino board.
This Arduino board transfers the data to the ESP8266 board through TX, RX pins.
### ESP8266
Finally, the ESP8266 board carries out the data to our backend running on our server with its WiFi module. ESP8266 achieves this by doing a HTTP POST request.
### Server
We have set up a server with our Postgres Database and our Spring Backend. This server listens for HTTP requests and receives the data from ESP8266. Received data gets saved into the Database.