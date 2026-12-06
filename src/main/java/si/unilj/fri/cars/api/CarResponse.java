package si.unilj.fri.cars.api;

import si.unilj.fri.cars.service.Car;

import java.util.UUID;

public record CarResponse(UUID id, String brand, String model, int productionYear) {

    static CarResponse from(Car car) {
        return new CarResponse(car.id(), car.brand(), car.model(), car.productionYear());
    }
}
