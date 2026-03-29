/**
 * @author Hernan J
 * @created 03/28/2026 8:08 p. m.
 */
package co.com.screenplay.api.questions.jsonplaceholder;

import co.com.screenplay.api.utils.jsonplaceholder.TestContext;
import net.serenitybdd.screenplay.*;

public class ResponseField implements Question<String> {

    private final String field;

    public ResponseField(String field) {
        this.field = field;
    }

    public static ResponseField value(String field) {
        return new ResponseField(field);
    }

    @Override
    public String answeredBy(Actor actor) {
        return TestContext.<io.restassured.response.Response>get("response")
                .jsonPath()
                .getString(field);
    }
}