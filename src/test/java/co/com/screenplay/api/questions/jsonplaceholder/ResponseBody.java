/**
 * @author Hernan J
 * @created 03/28/2026 6:44 p. m.
 */
package co.com.screenplay.api.questions.jsonplaceholder;
import net.serenitybdd.screenplay.*;
import net.serenitybdd.rest.SerenityRest;

public class ResponseBody implements Question<String> {

    public ResponseBody asString() {
        return new ResponseBody();
    }

    @Override
    public String answeredBy(Actor actor) {
        return SerenityRest.lastResponse().asString();
    }
}