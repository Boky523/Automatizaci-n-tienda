package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FiltrarPrecio implements Task {

    public static FiltrarPrecio filtrar(){
        return instrumented(FiltrarPrecio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(LoginPage.Selec_Filtro_Ordenar),
                Click.on(LoginPage.Selec_Filtro_MenorMayor)
        );
    }
}
