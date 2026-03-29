/**
 * @author Hernan J
 * @created 03/28/2026 8:09 p. m.
 */
package co.com.screenplay.api.questions.jsonplaceholder;

import co.com.screenplay.api.utils.jsonplaceholder.TestContext;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.io.InputStream;

public class ResponseSchema implements Question<Boolean> {

    private final String schemaPath;

    public ResponseSchema(String schemaPath) {
        this.schemaPath = schemaPath;
    }

    public static ResponseSchema matches(String schemaPath) {
        return new ResponseSchema(schemaPath);
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        Response response = TestContext.get("response");

        if (response == null) {
            throw new RuntimeException("Response es null en schema validation");
        }

        InputStream schema = getClass()
                .getClassLoader()
                .getResourceAsStream(schemaPath);

        if (schema == null) {
            throw new RuntimeException("No se encontró el schema: " + schemaPath);
        }

        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(schema));

        return true;
    }
}
