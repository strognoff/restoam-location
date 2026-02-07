package restoamar.service;

import org.springframework.stereotype.Service;
import restoamar.domain.Location;
import restoamar.repository.LocationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class LocationServiceImpl implements LocationService {

    private final LocationRepository locationRepository;

    public LocationServiceImpl(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @Override
    public Location save(Location location) {
        if (location.getId() == null) {
            location.setId(UUID.randomUUID());
        }
        if (location.getCreatedDate() == null) {
            location.setCreatedDate(Instant.now());
        }
        return locationRepository.save(location);
    }

    @Override
    public Location update(Location location) {
        if (location.getCreatedDate() == null && location.getId() != null) {
            Location existing = locationRepository.findById(location.getId()).orElse(null);
            if (existing != null) {
                location.setCreatedDate(existing.getCreatedDate());
            }
        }
        return locationRepository.save(location);
    }

    @Override
    public Location findOne(UUID id) {
        return locationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Location> findAll() {
        return locationRepository.findAll();
    }

    @Override
    public Page<Location> findAll(Pageable pageable, String name, String city, String country) {
        String nameFilter = name == null ? "" : name;
        String cityFilter = city == null ? "" : city;
        String countryFilter = country == null ? "" : country;
        return locationRepository.findByNameContainingIgnoreCaseAndCityContainingIgnoreCaseAndCountryContainingIgnoreCase(
                nameFilter, cityFilter, countryFilter, pageable);
    }

    @Override
    public boolean delete(UUID id) {
        Location location = locationRepository.findById(id).orElse(null);
        if (location != null) {
            locationRepository.delete(location);
            return true;
        }
        return false;
    }
}
