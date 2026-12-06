package si.unilj.fri.cars.service;

import java.util.UUID;

public record Car(UUID id, String brand, String model, int productionYear) {}
