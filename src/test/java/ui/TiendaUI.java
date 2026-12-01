package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TiendaUI {

    public static final Target PRODUCTO_POR_NOMBRE = Target.the("producto {0}")
            .locatedBy("//h5[normalize-space()='{0}']");

    public static final Target PRECIO_UNITARIO = Target.the("precio unitario del producto")
            .located(By.cssSelector("[data-test='unit-price']"));

    public static final Target INPUT_CANTIDAD = Target.the("campo de cantidad")
            .located(By.cssSelector("[data-test='quantity']"));

    public static final Target BOTON_AGREGAR_AL_CARRITO = Target.the("botón agregar al carrito")
            .located(By.cssSelector("[data-test='add-to-cart']"));

    public static final Target LINK_INICIO = Target.the("enlace a inicio")
            .located(By.cssSelector("[data-test='nav-home']"));

    public static final Target ICONO_CARRITO = Target.the("icono del carrito")
            .located(By.cssSelector("[data-test='nav-cart']"));

    public static final Target ALERTA_PRODUCTO_ANADIDO = Target.the("alerta de producto añadido al carrito")
            .locatedBy("//div[@role='alert' and contains(@class,'toast-message') and normalize-space()='Producto añadido al carrito.']");

    public static final Target ALERTA_CANTIDAD_ACTUALIZADA = Target.the("alerta de cantidad del producto actualizada")
            .locatedBy("//div[@role='alert' and contains(@class,'toast-message') and normalize-space()='Cantidad del producto actualizada.']");

    public static final Target TOTAL_CARRITO = Target.the("Total del carrito")
            .located(By.cssSelector("[data-test='cart-total']"));

    public static final Target CONTENEDOR_ORDENADO = Target.the("contenedor de productos ordenados")
            .locatedBy("//div[@data-test='sorting_completed']");

    public static final Target PRIMER_PRECIO = Target.the("precio del primer producto")
            .locatedBy("(//div[@data-test='sorting_completed']//span[@data-test='product-price'])[1]");

    public static final Target ULTIMO_PRECIO = Target.the("precio del último producto")
            .locatedBy("(//div[@data-test='sorting_completed']//span[@data-test='product-price'])[last()]");
}