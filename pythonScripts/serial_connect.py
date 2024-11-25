
import serial
import requests


arduino_port = "/dev/tty.usbmodem11301"  # port
baud_rate = 9600

# spring api
api_url = "http://localhost:8087/api/location"

#  serial con
ser = serial.Serial(arduino_port, baud_rate, timeout=1)

while True:
    try:
        # read data arduino
        line = ser.readline().decode('utf-8').strip()
        if line:
            print("Received:", line)

            # prase gps data
            latitude, longitude, timestamp = line.split(",")

            # send to backend
            payload = {
                "latitude": latitude,
                "longitude": longitude,
                "timestamp": timestamp
            }
            response = requests.post(api_url, json=payload)
            print("Response:", response.status_code)
    except Exception as e:
        print("Error:", e)
