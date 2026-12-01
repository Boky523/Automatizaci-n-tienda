package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CarritoUI;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TotalDelCarrito implements Question<Double> {

    public static TotalDelCarrito mostrado() {
        return new TotalDelCarrito();
    }

    @Override
    public Double answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(CarritoUI.TOTAL_CARRITO, isVisible()).forNoMoreThan(10).seconds()
        );

        String totalTexto = Text.of(CarritoUI.TOTAL_CARRITO).answeredBy(actor)
                .replace("$", "")
                .replace(",", "")
                .trim();

        return Double.parseDouble(totalTexto);
    }
}