package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoUI {

    public static final Target CANTIDAD_EN_CARRITO = Target.the("cantidad de {0} en el carrito")
            .locatedBy("//tr[contains(., '{0}')]//input[@data-test='product-quantity']");

    public static final Target TOTAL_CARRITO = Target.the("total del carrito")
            .located(By.cssSelector("[data-test='cart-total']"));
}