package de.likeherotozero.model;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

public class Emission2 {
    
    private Long id;

    @NotBlank(message = "Bitte ein Land eingeben.")
    @Size(max = 100,
          message = "Maximal 100 Zeichen erlaubt.")
    private String land;

    @NotNull(message = "Bitte ein Jahr eingeben.")
    @Min(value = 1900,
         message = "Das Jahr darf frühstens aus dem Jahr 1900 sein.")
    @Max(value = 2100,
         message = "Bitte ein gültiges Jahr eingeben.")
    private Integer jahr;

    @NotNull(message = "Bitte einen CO2-Wert eingeben.")
    @DecimalMin(value = "0.0",
        message = "Der CO2-Wert darf nicht negativ sein.")
    @Digits(integer = 15, fraction = 3,
        message = "Das System erfasst, maximal 15 Vorkommastellen und 3 Nachkommastellen.")
    private BigDecimal co2Kt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLand() {
        return land;
    }

    public void setLand(String land) {
        this.land = land;
    }

    public Integer getJahr() {
        return jahr;
    }

    public void setJahr(Integer jahr) {
        this.jahr = jahr;
    }

    public BigDecimal getCo2Kt() {
        return co2Kt;
    }

    public void setCo2Kt(BigDecimal co2Kt) {
        this.co2Kt = co2Kt;
    }
}
