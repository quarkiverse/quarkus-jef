package io.quarkiverse.jef.java.embedded.framework.it;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusIntegrationTest;

@QuarkusIntegrationTest
public class JefSmokeIT {

    @Test
    public void testJef() {
        given()
                .when().get("/jef-smoke")
                .then()
                .statusCode(200)
                .body(is("/dev/gpiochip0"));
    }
}