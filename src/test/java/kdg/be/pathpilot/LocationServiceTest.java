/*
package kdg.be.pathpilot;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import kdg.be.pathpilot.service.LocationService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class LocationServiceTest {
    @Autowired
    private LocationService locationService;

    @Autowired
    private GpsLocationRepository locationRepository;

    @Test
    public void testGetLocationsForDate() {
        // Setup mock data
        LocalDate today = LocalDate.now();
        GpsData gpsData = new GpsData();
        gpsData.setLatitude(51.188641 );
        gpsData.setLongitude(4.421776);
        gpsData.setTime(today.atStartOfDay());
        locationRepository.save(gpsData);

        // Test service
        List<GpsData> results = locationService.getLocationsByDate(today.toString());
        Assertions.assertFalse(results.isEmpty());
    }
}
*/
