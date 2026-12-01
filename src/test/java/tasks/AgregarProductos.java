package tasks;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.TiendaUI;

import java.util.HashMap;
import java.util.Map;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarProductos implements Task {

    private final DataTable tablaProductos;

    public AgregarProductos(DataTable tablaProductos) {
        this.tablaProductos = tablaProductos;
    }

    public static AgregarProductos desdeTabla(DataTable tablaProductos) {
        return Tasks.instrumented(AgregarProductos.class, tablaProductos);
    }

    //
    @Override
    public <T extends Actor> void performAs(T actor) {

        //es un json
        Map<String, Double> preciosUnitarios = new HashMap<>();
        Map<String, Integer> cantidades = new HashMap<>();

        var filas = tablaProductos.asMaps(String.class, String.class);

        for (var fila : filas) {
            String nombre = fila.get("producto");
            int cantidad = Integer.parseInt(fila.get("cantidad"));

            actor.attemptsTo(
                    WaitUntil.the(TiendaUI.PRODUCTO_POR_NOMBRE.of(nombre), isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(TiendaUI.PRODUCTO_POR_NOMBRE.of(nombre)),
                    WaitUntil.the(TiendaUI.PRECIO_UNITARIO, isVisible()).forNoMoreThan(10).seconds()
            );

            String precioTexto = Text.of(TiendaUI.PRECIO_UNITARIO).answeredBy(actor)
                    .replace("$", "").replace(",", "").trim();
            double precio = Double.parseDouble(precioTexto);

            preciosUnitarios.put(nombre, precio);
            cantidades.put(nombre, cantidad);

            actor.attemptsTo(
                    Enter.theValue(String.valueOf(cantidad)).into(TiendaUI.INPUT_CANTIDAD),
                    Click.on(TiendaUI.BOTON_AGREGAR_AL_CARRITO),
                    WaitUntil.the(TiendaUI.ALERTA_PRODUCTO_ANADIDO, isVisible()).forNoMoreThan(5).seconds(),
                    Click.on(TiendaUI.LINK_INICIO)
            );
        }

        actor.remember("PRECIOS_PRODUCTOS", preciosUnitarios);
        actor.remember("CANTIDADES_PRODUCTOS", cantidades);

        actor.attemptsTo(
                Click.on(TiendaUI.ICONO_CARRITO)
        );
    }
}