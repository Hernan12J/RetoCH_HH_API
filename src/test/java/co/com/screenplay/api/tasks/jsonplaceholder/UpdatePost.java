/**
 * @author Hernan J
 * @created 03/28/2026 6:41 p. m.
 */
package co.com.screenplay.api.tasks.jsonplaceholder;

import co.com.screenplay.api.models.PostRequest;
import co.com.screenplay.api.services.PostService;
import co.com.screenplay.api.utils.jsonplaceholder.ApiResponseHandler;
import co.com.screenplay.api.utils.jsonplaceholder.PostDataGenerator;
import co.com.screenplay.api.utils.jsonplaceholder.TestContext;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import io.restassured.response.Response;

public class UpdatePost implements Task {

    public static UpdatePost now() {
        return new UpdatePost();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        int id = 1;
        PostRequest updatedPost = PostDataGenerator.randomPost();

        Response response = PostService.update(id, updatedPost);
        ApiResponseHandler.handle(response);
        TestContext.set("updatedTitle", updatedPost.getTitle());
    }
}
