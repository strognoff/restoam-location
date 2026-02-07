package restoamar.repository;

import restoamar.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LocationRepository extends JpaRepository<Location, UUID> {
    Page<Location> findByNameContainingIgnoreCaseAndCityContainingIgnoreCaseAndCountryContainingIgnoreCase(
            String name, String city, String country, Pageable pageable);
}
