package si.unilj.fri.cars.persistence;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import si.unilj.fri.cars.service.Car;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class CarStore {

    private final CarRepository repository;

    @Inject
    CarStore(CarRepository repository) {
        this.repository = repository;
    }

    public Car save(Car car) {

        return car;
    }

    public List<Car> findAll() {
        return repository.listAll().stream().map(CarStore::toCar).toList();
    }

    public Optional<Car> findById(UUID id) {
        return repository.findByIdOptional(id).map(CarStore::toCar);
    }

    private static Car toCar(CarEntity e) {
        return new Car(e.id, e.brand, e.model, e.productionYear);
    }
}
