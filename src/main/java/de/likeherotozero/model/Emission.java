
package de.likeherotozero.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
    name = "emissionen",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"land", "jahr"}
    )
)
public class Emission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "land", nullable = false)
    private String land;

    @Column(name = "jahr", nullable = false)
    private Integer jahr;

    @Column(name = "co2_kt",
            nullable = false,
            precision = 18,
            scale = 3)
    private BigDecimal co2Kt;

    public Emission() {
    }

    public Emission(String land, Integer jahr,
                    BigDecimal co2Kt) {
        this.land = land;
        this.jahr = jahr;
        this.co2Kt = co2Kt;
    }

    public Long getId() {
        return id;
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
