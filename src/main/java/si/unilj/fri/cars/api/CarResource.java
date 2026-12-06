package si.unilj.fri.cars.api;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import si.unilj.fri.cars.service.Car;
import si.unilj.fri.cars.service.CarService;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Path("/cars")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CarResource {

    private final CarService service;

    @Inject
    CarResource(CarService service) {
        this.service = service;
    }

    @POST
    public Response createCar(@Valid CarRequest request) {
        Car car = service.createCar(request.brand(), request.model(), request.productionYear());
        return Response.created(URI.create("/api/v1/cars/" + car.id()))
                .entity(CarResponse.from(car))
                .build();
    }

    @GET
    public List<CarResponse> getCars() {
        return service.getCars().stream().map(CarResponse::from).toList();
    }

    @GET
    @Path("/{id}")
    public CarResponse getCarById(@PathParam("id") UUID id) {
        return CarResponse.from(service.getCar(id));
    }
}
