/**
 * @author Hernan J
 * @created 03/28/2026 6:40 p. m.
 */
package co.com.screenplay.api.tasks.jsonplaceholder;
import co.com.screenplay.api.services.PostService;
import co.com.screenplay.api.utils.jsonplaceholder.ApiResponseHandler;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import io.restassured.response.Response;

public class GetPost implements Task {

    public static GetPost current() {
        return new GetPost();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        Integer id = 1;

        if (id == null) {
            throw new RuntimeException("No hay postId en contexto");
        }

        Response response = PostService.get(id);

        ApiResponseHandler.handle(response);
    }
}
