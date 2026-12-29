package de.likeherotozero.repository;

import de.likeherotozero.model.Emission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface EmissionRepository
        extends JpaRepository<Emission, Long> {

        @Query("SELECT DISTINCT e.land FROM Emission e ORDER BY e.land")
    List<String> findAllLaender();

    Optional<Emission> findFirstByLandOrderByJahrDesc(String land);

    Optional<Emission> findByLandAndJahr(String land, Integer jahr);
}
