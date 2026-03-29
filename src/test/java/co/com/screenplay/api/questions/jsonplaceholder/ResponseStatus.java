/**
 * @author Hernan J
 * @created 03/28/2026 6:44 p. m.
 */
package co.com.screenplay.api.questions.jsonplaceholder;

import co.com.screenplay.api.utils.jsonplaceholder.TestContext;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ResponseStatus implements Question<Integer> {

    public static ResponseStatus code() {
        return new ResponseStatus();
    }

    @Override
    public Integer answeredBy(Actor actor) {
        return TestContext.<io.restassured.response.Response>get("response")
                .getStatusCode();
    }
}
