package kdg.be.pathpilot;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class MockDataInserter implements CommandLineRunner {

    private final GpsLocationRepository gpsLocationRepository;

    public MockDataInserter(GpsLocationRepository gpsLocationRepository) {
        this.gpsLocationRepository = gpsLocationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        LocalDate today = LocalDate.now().minusDays(1);
        for (int i = 0; i < 10; i++) {
            GpsData data = new GpsData();
            data.setLatitude(51.188641 + Math.random() * 0.00017);
            data.setLongitude(4.421776 + Math.random() * 0.00005);
            data.setTime(today.atTime(LocalTime.of((int)(Math.random() * 24), (int)(Math.random() * 60))));
            gpsLocationRepository.save(data);
        }
    }
}
