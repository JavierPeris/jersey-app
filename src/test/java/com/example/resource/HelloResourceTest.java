package com.example.resource;

import com.example.JerseyApplication;
import com.example.model.Greeting;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.Test;

import javax.ws.rs.client.Entity;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class HelloResourceTest extends JerseyTest {

    @Override
    protected Application configure() {
        return new JerseyApplication();
    }

    @Test
    public void testGreetReturnsOkWithValidName() {
        Greeting request = new Greeting();
        request.setName("World");

        Response response = target("/hello")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(request));

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());

        Greeting greeting = response.readEntity(Greeting.class);
        assertNotNull(greeting);
        assertEquals("World", greeting.getName());
        assertEquals("Hello, World!", greeting.getMessage());
    }

    @Test
    public void testGreetReturnsBadRequestWhenNameIsEmpty() {
        Greeting request = new Greeting();
        request.setName("");

        Response response = target("/hello")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(request));

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());

        Greeting greeting = response.readEntity(Greeting.class);
        assertNotNull(greeting);
        assertNotNull(greeting.getMessage());
        assertEquals("Name must not be empty", greeting.getMessage());
    }

    @Test
    public void testGreetReturnsBadRequestWhenBodyIsNull() {
        Response response = target("/hello")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(new Greeting()));

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
    }
}
