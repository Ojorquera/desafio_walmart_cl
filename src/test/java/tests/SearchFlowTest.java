// tests/SearchFlowTest.java
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;
import pages.ProductPage;

public class SearchFlowTest extends BaseTest {

    @Test(description = "Validar búsqueda y acceso a detalle de producto")
    public void searchAndOpenProduct() {
        HomePage home = new HomePage(driver, wait);
        Assert.assertTrue(home.isCartVisible(), "El carrito debe ser visible en el home");

        SearchResultsPage results = home.search("MacBook");
        int count = results.resultCount();
        Assert.assertTrue(count > 0, "Debe haber resultados para 'MacBook'");

        ProductPage product = results.openResultByIndex(0);
        product.addToCart();
        Assert.assertTrue(product.isSuccessAlertDisplayed(), "Debe mostrarse alerta de éxito al añadir al carrito");
    }
}
