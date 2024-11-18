import serial
import requests
import time

# port
ser = serial.Serial('/dev/tty.usbmodem1201', 9600, timeout=1)

# spring url
SPRING_BOOT_URL = 'http://localhost:8087/gps/location'

def send_to_spring_boot(lat, lon, timestamp):
    """Send GPS data to Spring Boot server."""
    payload = {'latitude': lat, 'longitude': lon, 'time': timestamp}
    try:
        response = requests.post(SPRING_BOOT_URL, json=payload)
        if response.status_code == 200:
            print("Data sent successfully")
        else:
            print(f"Failed to send data: {response.status_code}")
    except Exception as e:
        print(f"Error sending data: {e}")

def main():
    while True:
        #read from ardiuno
        if ser.in_waiting > 0:
            data = ser.readline().decode('utf-8').strip()
            print(f"Received: {data}")
            try:
                lat, lon, timestamp = data.split(',')
                send_to_spring_boot(lat, lon, timestamp)
            except ValueError as e:
                print(f"Error parsing data: {e}")
        time.sleep(1)

if __name__ == "__main__":
    main()
