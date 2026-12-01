package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import questions.TotalDelCarrito;
import tasks.AgregarProductos;
import tasks.ModificarCantidadEnCarrito;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.notNullValue;

public class CarritoStepDefinitions {


    @Before
    public void configurarEscenario() {
        //Montando el escenario que se queda en onStage
        OnStage.setTheStage(new OnlineCast());
        //Creando un actor en el escenario de onStage
        OnStage.theActorCalled("Comprador");
    }

    private static final String URL_TIENDA = "https://practicesoftwaretesting.com";

    //Seguro de que exista un actor en onStage
    private Actor usuario() {
        try {
            return OnStage.theActorInTheSpotlight();
        } catch (NullPointerException | IllegalStateException e) {
            OnStage.setTheStage(new OnlineCast());
            return OnStage.theActorCalled("Comprador");
        }
    }



    @Given("que el usuario se encuentra en la página principal de la tienda")
    public void queElUsuarioSeEncuentraEnLaPaginaPrincipalDeLaTienda() {
        usuario().attemptsTo(
                Open.url(URL_TIENDA)
        );
    }

    @When("agrega los siguientes productos al carrito:")
    public void agregaLosSiguientesProductosAlCarrito(DataTable dataTable) {
        usuario().attemptsTo(
                AgregarProductos.desdeTabla(dataTable)
        );
    }

    @Then("el total del carrito debería coincidir con el cálculo esperado")
    public void elTotalDelCarritoDeberiaCoincidirConElCalculoEsperado() {
        validarTotalEsperado();
    }

    @When("modifica la cantidad del producto {string} a {int} unidades en el carrito")
    public void modificaLaCantidadDelProductoAUnidadesEnElCarrito(String producto, Integer nuevaCantidad) {
        usuario().attemptsTo(
                ModificarCantidadEnCarrito.delProducto(producto, nuevaCantidad)
        );
    }

    @Then("el total del carrito debería actualizarse y coincidir con el nuevo cálculo esperado")
    public void elTotalDelCarritoDeberiaActualizarseYCoincidirConElNuevoCalculoEsperado() {
        validarTotalEsperado();
    }




    private void validarTotalEsperado() {
        Map<String, Double> precios = usuario().recall("PRECIOS_PRODUCTOS");
        Map<String, Integer> cantidades = usuario().recall("CANTIDADES_PRODUCTOS");

        assertThat("No se encontraron precios guardados en memoria", precios, notNullValue());
        assertThat("No se encontraron cantidades guardadas en memoria", cantidades, notNullValue());

        double totalEsperado = 0.0;
        for (Map.Entry<String, Integer> entry : cantidades.entrySet()) {
            String nombreProducto = entry.getKey();
            int cantidad = entry.getValue();
            double precioUnitario = precios.get(nombreProducto);
            totalEsperado += precioUnitario * cantidad;
        }

        Double totalMostrado = usuario().asksFor(TotalDelCarrito.mostrado());
        assertThat("El total del carrito no coincide con el cálculo esperado",
                totalMostrado, closeTo(totalEsperado, 0.01));
    }
}