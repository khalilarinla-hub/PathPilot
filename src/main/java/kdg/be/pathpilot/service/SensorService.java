package kdg.be.pathpilot.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.fazecast.jSerialComm.SerialPort;

@Service
public class SensorService {

    private String latestDistance = "No data yet";

    @Value("${sensor.reading.enabled}")
    private boolean sensorReadingEnabled;

    public SensorService() {
    }

    @PostConstruct
    public void startReadingSerialData() {
        if (!sensorReadingEnabled) {
            System.out.println("Sensor reading is disabled.");
            return;
        }

        SerialPort comPort = SerialPort.getCommPort("/dev/tty.usbserial-1420");
        comPort.setBaudRate(9600);

        try {
            if (!comPort.openPort()) {
                System.err.println("Error: Could not open serial port!");
                return;
            }

            new Thread(() -> {
                try {
                    while (comPort.isOpen()) {
                        byte[] readBuffer = new byte[1024];
                        int numRead = comPort.readBytes(readBuffer, readBuffer.length);
                        if (numRead > 0) {
                            latestDistance = new String(readBuffer, 0, numRead);
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error reading from serial port: " + e.getMessage());
                } finally {
                    comPort.closePort();
                }
            }).start();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }

    public String getLatestDistance() {
        return latestDistance;
    }
}