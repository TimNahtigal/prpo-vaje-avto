package si.unilj.fri.cars;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * End-to-end test through all three layers. Quarkus Dev Services starts a temporary
 * PostgreSQL container automatically (Docker must be running), and Liquibase creates the schema.
 */
@QuarkusTest
class CarResourceTest {

    @Test
    void createThenGet() {
        String id = given().contentType("application/json")
                .body("{\"brand\":\"Toyota\",\"model\":\"Yaris\",\"productionYear\":2020}")
                .when().post("/cars")
                .then().statusCode(201).header("Location", containsString("/cars/"))
                .body("brand", is("Toyota")).body("id", notNullValue())
                .extract().path("id");

        given().when().get("/cars/" + id)
                .then().statusCode(200).body("model", is("Yaris")).body("productionYear", is(2020));

        given().when().get("/cars")
                .then().statusCode(200).body("id", hasItem(id));
    }

    @Test
    void unknownIdIs404() {
        given().when().get("/cars/00000000-0000-0000-0000-000000000000").then().statusCode(404);
    }

    @Test
    void invalidBodyIs400() {
        given().contentType("application/json")
                .body("{\"brand\":\"\",\"model\":\"Yaris\",\"productionYear\":2020}")
                .when().post("/cars").then().statusCode(400);
    }
}
