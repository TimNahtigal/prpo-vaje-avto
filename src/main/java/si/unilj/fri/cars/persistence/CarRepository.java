package si.unilj.fri.cars.persistence;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

@ApplicationScoped
public class CarRepository implements PanacheRepositoryBase<CarEntity, UUID> {
}
