package io.quarkiverse.jef.java.embedded.framework.it;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import io.quarkiverse.jef.java.embedded.framework.runtime.gpio.GPIOManager;

@Path("/jef-smoke")
public class JefSmokeResource {

    @Inject
    GPIOManager gpioManager;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String smoke() {
        return gpioManager.getBuses().get("gpio1");
    }
}