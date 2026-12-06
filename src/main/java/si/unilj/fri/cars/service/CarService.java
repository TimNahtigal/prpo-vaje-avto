package si.unilj.fri.cars.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import si.unilj.fri.cars.persistence.CarStore;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class CarService {

    private final CarStore store;

    @Inject
    CarService(CarStore store) {
        this.store = store;
    }

    @Transactional
    public Car createCar(String brand, String model, int productionYear) {
        return store.save(new Car(UUID.randomUUID(), brand, model, productionYear));
    }

    @Transactional
    public List<Car> getCars() {
        return store.findAll();
    }

    @Transactional
    public Car getCar(UUID id) {
        return store.findById(id).orElseThrow(() -> new CarNotFoundException(id));
    }
}
