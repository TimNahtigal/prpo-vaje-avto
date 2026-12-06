package si.unilj.fri.cars.service;

import java.util.UUID;

public class CarNotFoundException extends RuntimeException {
    public CarNotFoundException(UUID id) {
        super("Car " + id + " not found");
    }
}
