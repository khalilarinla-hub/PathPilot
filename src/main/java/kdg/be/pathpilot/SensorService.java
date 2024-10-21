package kdg.be.pathpilot;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import com.fazecast.jSerialComm.SerialPort;

@Service
public class SensorService {

    private String latestDistance = "No data yet";

    @PostConstruct
    public void startReadingSerialData() {
        SerialPort comPort = SerialPort.getCommPort("COM3");
        comPort.setBaudRate(9600);

        // Open the port
        if (!comPort.openPort()) {
            System.out.println("Error: Could not open serial port!");
            return;
        }

        // Create a new thread to read data in the background
        new Thread(() -> {
            while (comPort.isOpen()) {
                // Buffer to read data from the serial port
                byte[] readBuffer = new byte[1024];

                int numBytes = comPort.readBytes(readBuffer, readBuffer.length);
                if (numBytes > 0) {
                    // Convert byte array to string
                    String distanceData = new String(readBuffer, 0, numBytes).trim();
                    System.out.println("Received data: " + distanceData);
                    latestDistance = distanceData;
                }
            }
        }).start();

    }

    public String getLatestDistance() {
        return latestDistance;
    }


}
