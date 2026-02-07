package restoamar.service;

import restoamar.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface LocationService {
    Location save(Location location);
    Location update(Location location);
    Location findOne(UUID id);
    List<Location> findAll();
    Page<Location> findAll(Pageable pageable, String name, String city, String country);
    boolean delete(UUID id);
}
