package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import tasks.FiltrarCategoria;
import tasks.FiltrarPrecio;
import ui.TiendaUI;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.lessThanOrEqualTo;

public class FiltradoStepDefinitions {


    public String urlInicio = "https://practicesoftwaretesting.com";


    @Given("El usuario se encuentra en la pagina principal")
    public void Elusuarioseencuentraenlapaginaprincipal() {
        theActorInTheSpotlight().attemptsTo(
                Open.url(urlInicio)
        );
    }

    @When("Selecciona el filtrado de menor a mayor por precio")
    public void Seleccionaelfiltradodemenoramayorporprecio(){
        theActorInTheSpotlight().attemptsTo(
                FiltrarPrecio.filtrar()
        );
    }

  @Then("El sistema organiza los productos de menor a mayor por el precio")
    public void Elsistemaorganizalosproductosdemenoramayorporelprecio(){
      theActorInTheSpotlight().attemptsTo(
              WaitUntil.the(TiendaUI.CONTENEDOR_ORDENADO, isVisible()).forNoMoreThan(5).seconds()
      );

      String textoPrimero = Text.of(TiendaUI.PRIMER_PRECIO).answeredBy(theActorInTheSpotlight())
              .replace("$", "").replace(",", "").trim();
      String textoUltimo = Text.of(TiendaUI.ULTIMO_PRECIO).answeredBy(theActorInTheSpotlight())
              .replace("$", "").replace(",", "").trim();

      double primerPrecio = Double.parseDouble(textoPrimero);
      double ultimoPrecio = Double.parseDouble(textoUltimo);

      assertThat("El primer producto debería ser más barato que el último", primerPrecio, lessThanOrEqualTo(ultimoPrecio));
  }

  @When("Selecciona filtrado por una categoria")
          public void Seleccionafiltradoporunacategoria(){
      theActorInTheSpotlight().attemptsTo(
              FiltrarCategoria.FiltroCategoria()
      );
  }
}
