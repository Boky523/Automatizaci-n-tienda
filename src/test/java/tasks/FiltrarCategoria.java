package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FiltrarCategoria implements Task {

    public static FiltrarCategoria FiltroCategoria() {
        return instrumented(FiltrarCategoria.class);
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(LoginPage.CATEGORIA_HAND_TOOLS)
        );
    }
}
