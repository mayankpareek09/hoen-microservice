
package com.example;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.*;

@Path("/search")
@Produces(MediaType.APPLICATION_JSON)
public class HoenResource {

    @GET
    public Map<String, Object> search(@QueryParam("city") String city) {

        List<String> hotels = Arrays.asList("Hoen Hotel", "Sea View Resort");
        List<String> cars = Arrays.asList("Island Car Rentals", "Hoen Drive");

        Map<String, Object> response = new HashMap<>();
        response.put("city", city);
        response.put("hotels", hotels);
        response.put("car_rentals", cars);

        return response;
    }
}
