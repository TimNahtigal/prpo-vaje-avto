package si.unilj.fri.cars.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import si.unilj.fri.cars.service.CarNotFoundException;

@Provider
public class CarNotFoundMapper implements ExceptionMapper<CarNotFoundException> {

    @Override
    public Response toResponse(CarNotFoundException e) {
        return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
    }
}
