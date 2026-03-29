/**
 * @author Hernan J
 * @created 03/28/2026 8:04 p. m.
 */
package co.com.screenplay.api.utils.jsonplaceholder;

import co.com.screenplay.api.models.PostRequest;
import com.github.javafaker.Faker;

public class PostDataGenerator {

    private static final Faker faker = new Faker();

    public static PostRequest randomPost() {
        return new PostRequest(
                faker.book().title(),
                faker.lorem().sentence(),
                1
        );
    }

    public static PostRequest randomUpdatedPost() {
        return new PostRequest(
                faker.book().title(),
                faker.lorem().sentence(),
                1
        );
    }
}