/**
 * @author Hernan J
 * @created 03/28/2026 6:39 p. m.
 */
package co.com.screenplay.api.tasks.jsonplaceholder;

import co.com.screenplay.api.models.PostRequest;
import co.com.screenplay.api.services.PostService;
import co.com.screenplay.api.utils.jsonplaceholder.ApiResponseHandler;
import co.com.screenplay.api.utils.jsonplaceholder.PostDataGenerator;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import io.restassured.response.Response;

public class CreatePost implements Task {

    public static CreatePost now() {
        return new CreatePost();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        PostRequest post = PostDataGenerator.randomPost();
        Response response = PostService.create(post);

        ApiResponseHandler.handle(response);
        ApiResponseHandler.savePostData(response, post.getTitle());
    }
}