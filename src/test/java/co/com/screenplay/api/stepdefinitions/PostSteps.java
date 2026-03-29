/**
 * @author Hernan J
 * @created 03/28/2026 6:47 p. m.
 */
package co.com.screenplay.api.stepdefinitions;
import co.com.screenplay.api.questions.jsonplaceholder.ResponseField;
import co.com.screenplay.api.questions.jsonplaceholder.ResponseSchema;
import co.com.screenplay.api.questions.jsonplaceholder.ResponseStatus;
import co.com.screenplay.api.tasks.jsonplaceholder.DeletePost;
import co.com.screenplay.api.tasks.jsonplaceholder.GetPost;
import co.com.screenplay.api.tasks.jsonplaceholder.UpdatePost;
import co.com.screenplay.api.tasks.jsonplaceholder.CreatePost;
import co.com.screenplay.api.utils.jsonplaceholder.TestContext;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.actors.*;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.core.IsNull.nullValue;

public class PostSteps {

    @Before
    public void setup() {
        OnStage.setTheStage(new OnlineCast());
        TestContext.clear();
    }

    @Dado("que {string} consume el servicio")
    public void actor(String nombre) {
        OnStage.theActorCalled(nombre).can(
                CallAnApi.at("https://jsonplaceholder.typicode.com")
        );
    }

    @Cuando("crea un post")
    public void createPost() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreatePost.now()
        );
    }

    @Cuando("consulta el post")
    public void consultaPost() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                GetPost.current()
        );
    }

    @Cuando("actualiza el post")
    public void updatePost() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                UpdatePost.now()
        );
    }

    @Cuando("elimina el post")
    public void deletePost() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                DeletePost.now()
        );
    }

    @Entonces("valida el post consultado")
    public void validaPostConsultado() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(ResponseField.value("id"), notNullValue()),
                seeThat(ResponseField.value("userId"), notNullValue())
        );
    }

    @Entonces("la respuesta debe ser {int}")
    public void validateStatus(int status) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ResponseStatus.code(), equalTo(status))
        );
    }

    @Entonces("valida los datos del post")
    public void validatePost() {

        String expectedTitle = TestContext.get("title");

        OnStage.theActorInTheSpotlight().should(
                seeThat(ResponseField.value("title"), equalTo(expectedTitle)),
                seeThat(ResponseField.value("id"), notNullValue())
        );
    }

    @Entonces("el schema es valido")
    public void schema() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ResponseSchema.matches("schemas/post-schema.json"))
        );
    }

    @Entonces("valida los datos actualizados")
    public void validateUpdate() {

        String expectedTitle = TestContext.get("updatedTitle");

        OnStage.theActorInTheSpotlight().should(
                seeThat(ResponseField.value("title"), equalTo(expectedTitle)),
                seeThat(ResponseField.value("id"), notNullValue())
        );
    }

    @Entonces("el post es eliminado correctamente")
    public void validateDelete() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(ResponseStatus.code(), equalTo(200))
        );
    }

}
