package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class RegisteredCheckoutFlowTest extends BaseTest {

    @Test(description = "Validar checkout completo de usuario registrado con credenciales en duro")
    public void checkoutAsRegisteredUser() {
        try {
            // Abrir Home
            HomePage home = new HomePage(driver, wait);
            SearchResultsPage results = home.search("iPhone");
            Assert.assertTrue(results.resultCount() > 0, "Debe haber resultados para 'iPhone'");

            // Añadir productos al carrito
            results.addFirstResultToCart();
            home.search("MacBook");
            SearchResultsPage macResults = new SearchResultsPage(driver, wait);
            macResults.addFirstResultToCart();

            // Espera para evitar que se cuelge el flujo
            Thread.sleep(1000);

            // Abrir carrito
            CartPage cart = new CartPage(driver, wait).openCart();

            // Validar productos en el carrito
            String[] expectedItems = {"iPhone", "MacBook"};
            Assert.assertTrue(cart.validateCartItems(expectedItems),
                    "Los productos esperados no están en el carrito.");

            // Proceder al checkout
            CheckoutPage checkout = cart.goToCheckout();
            Assert.assertTrue(checkout.isCheckoutLoaded(), "Checkout debe cargar correctamente");

            // Login de cliente existente
            LoginPage loginPage = new LoginPage(driver, wait);
            loginPage.loginCheckout("qa.existing2@example.com", "Passw0rd!");

            // Seleccionar checkout registrado
            checkout.selectRegisteredCheckoutIfPresent();

            // Completar datos de envío y pago
            checkout.fillShippingAndPayment();

            // Confirmar pedido
            Assert.assertTrue(checkout.isOrderConfirmed(), "Pedido debe confirmarse con éxito");

        } catch (Exception e) {
            System.err.println("Error en el flujo de checkout registrado: " + e.getMessage());
            Assert.fail("Excepción durante la ejecución del test");
        }
    }
}
