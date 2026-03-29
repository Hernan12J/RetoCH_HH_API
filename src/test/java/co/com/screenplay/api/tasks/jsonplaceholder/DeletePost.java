/**
 * @author Hernan J
 * @created 03/28/2026 6:42 p. m.
 */
package co.com.screenplay.api.tasks.jsonplaceholder;

import co.com.screenplay.api.services.PostService;
import co.com.screenplay.api.utils.jsonplaceholder.ApiResponseHandler;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import io.restassured.response.Response;

public class DeletePost implements Task {

    public static DeletePost now() {
        return new DeletePost();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        int id = 1;

        Response response = PostService.delete(id);
        ApiResponseHandler.handle(response);
    }
}
