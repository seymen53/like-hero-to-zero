
package de.likeherotozero.config;

import de.likeherotozero.model.Emission;
import de.likeherotozero.repository.EmissionRepository;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoDataConfig {

    @Bean
    CommandLineRunner demoDaten(
            EmissionRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                repository.save(new Emission(
                    "Testland", 2023,
                    new BigDecimal("1200.000")
                ));

                repository.save(new Emission(
                    "Testland", 2024,
                    new BigDecimal("1100.000")
                ));

                repository.save(new Emission(
                    "Musterstaat", 2024,
                    new BigDecimal("900.000")
                ));
            }
        };
    }
}
