package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target SIGN_IN_NAV_LINK = Target.the("enlace de navegación Sign in")
            .located(By.cssSelector("[data-test='nav-sign-in']"));

    public static final Target EMAIL_INPUT = Target.the("campo de correo electrónico")
            .located(By.id("email"));

    public static final Target PASSWORD_INPUT = Target.the("campo de contraseña")
            .located(By.id("password"));

    public static final Target LOGIN_BUTTON = Target.the("botón Login")
            .located(By.cssSelector("[data-test='login-submit']"));

    public static final Target LOGIN_ERROR_MESSAGE = Target.the("mensaje de error de inicio de sesión")
            .locatedBy("[data-test='login-error']");

    public static final Target ENLACE_REGISTRARSE = Target.the("Boton de registra usuario")
            .locatedBy("[data-test='register-link']");

    public static final Target Selec_Filtro_Ordenar = Target.the("Select para ordenar")
            .located(By.cssSelector("[data-test='sort']"));

    public static final Target Selec_Filtro_MenorMayor = Target.the("opción ordenar por precio de menor a mayor")
            .locatedBy("//option[@value='price,asc']");
}