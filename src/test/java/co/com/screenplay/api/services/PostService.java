/**
 * @author Hernan J
 * @created 03/28/2026 8:29 p. m.
 */
package co.com.screenplay.api.services;

import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import static io.restassured.RestAssured.given;

public class PostService {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    public static Response create(Object body) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(body)
                .post("/posts");
    }

    public static Response get(int id) {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .get("/posts/" + id);
    }

    public static Response update(int id, Object body) {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(body)
                .put("/posts/" + id);
    }

    public static Response delete(int id) {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .delete("/posts/" + id);
    }
}
