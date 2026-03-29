/**
 * @author Hernan J
 * @created 03/28/2026 8:53 p. m.
 */
package co.com.screenplay.api.utils.jsonplaceholder;

import io.restassured.response.Response;
import net.serenitybdd.core.Serenity;

public class ApiResponseHandler {

    public static void handle(Response response) {

        if (response == null) {
            throw new RuntimeException("Response es null - fallo en el servicio");
        }

        if (response.getStatusCode() == 0) {
            throw new RuntimeException("Status code 0 - problema de conexión");
        }
        TestContext.set("response", response);

        System.out.println("====== API RESPONSE ======");
        response.prettyPrint();

        String responseBody = response.getBody().asPrettyString();
        Serenity.recordReportData()
                .withTitle("API response")
                .andContents(responseBody);
    }

    public static void savePostData(Response response, String title) {

        TestContext.set("title", title);

        Integer id = response.jsonPath().getInt("id");

        if (id == null) {
            throw new RuntimeException(" ID no viene en la respuesta");
        }

        TestContext.set("postId", id);
    }
}