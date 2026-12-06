package si.unilj.fri.cars.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "car")
public class CarEntity {

    @Id
    UUID id;

    String brand;

    String model;

    @Column(name = "production_year")
    int productionYear;

    // Rabi obstajat
    protected CarEntity() {}

    CarEntity(UUID id, String brand, String model, int productionYear) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
    }
}
