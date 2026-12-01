package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;
import ui.CarritoUI;
import ui.TiendaUI;

import java.util.Map;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.not;

public class ModificarCantidadEnCarrito implements Task {

    private final String producto;
    private final int nuevaCantidad;

    public ModificarCantidadEnCarrito(String producto, int nuevaCantidad) {
        this.producto = producto;
        this.nuevaCantidad = nuevaCantidad;
    }

    public static ModificarCantidadEnCarrito delProducto(String producto, int nuevaCantidad) {
        return Tasks.instrumented(ModificarCantidadEnCarrito.class, producto, nuevaCantidad);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var inputCantidad = CarritoUI.CANTIDAD_EN_CARRITO.of(producto);
        String totalAnterior = Text.of(TiendaUI.TOTAL_CARRITO).answeredBy(actor).trim();

        actor.attemptsTo(
                Click.on(inputCantidad),
                Enter.theValue(Keys.chord(Keys.CONTROL, "a")).into(inputCantidad),
                Hit.the(Keys.BACK_SPACE).into(inputCantidad),
                Enter.theValue(String.valueOf(nuevaCantidad)).into(inputCantidad),
                Hit.the(Keys.TAB).into(inputCantidad),
                WaitUntil.the(TiendaUI.ALERTA_CANTIDAD_ACTUALIZADA, isVisible()).forNoMoreThan(5).seconds(),
                WaitUntil.the(TiendaUI.TOTAL_CARRITO, not(containsText(totalAnterior))).forNoMoreThan(10).seconds()
        );

        Map<String, Integer> cantidades = actor.recall("CANTIDADES_PRODUCTOS");
        if (cantidades != null) {
            cantidades.put(producto, nuevaCantidad);
            actor.remember("CANTIDADES_PRODUCTOS", cantidades);
        }
    }
}