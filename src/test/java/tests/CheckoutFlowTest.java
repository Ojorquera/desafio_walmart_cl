// tests/CheckoutFlowTest.java
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutFlowTest extends BaseTest {

    @Test(description = "Validar carrito y acceso a checkout como invitado")
    public void addToCartAndCheckout() {
        HomePage home = new HomePage(driver, wait);
        SearchResultsPage results = home.search("iPhone");
        Assert.assertTrue(results.resultCount() > 0, "Debe haber resultados para 'iPhone'");

        results.addFirstResultToCart();

        CartPage cart = new CartPage(driver, wait).openCart();
        CheckoutPage checkout = cart.goToCheckout();
        Assert.assertTrue(checkout.isCheckoutLoaded(), "Checkout debe cargar correctamente");
        checkout.selectGuestCheckoutIfPresent();
    }
}
