package com.example.resource;

import com.example.model.Greeting;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/hello")
public class HelloResource {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response greet(Greeting greeting) {
        if (greeting == null || greeting.getName() == null || greeting.getName().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new Greeting(null, "Name must not be empty"))
                    .build();
        }

        Greeting response = new Greeting(greeting.getName(), "Hello, " + greeting.getName() + "!");
        return Response.ok(response).build();
    }
}
