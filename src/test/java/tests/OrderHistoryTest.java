package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.LoginPage;
import pages.OrderHistoryPage;

public class OrderHistoryTest extends BaseTest {

    @Test(description = "Validar consulta de historial de pedidos")
    public void viewOrderHistory() {
        LoginPage login = new LoginPage(driver, wait).open();
        AccountPage account = login.login("qa.existing2@example.com", "Passw0rd!");

        OrderHistoryPage history = account.goToOrderHistory();
        Assert.assertTrue(history.isHistoryTableVisible(), "Tabla de historial debe ser visible");
        Assert.assertTrue(history.hasAtLeastOneOrder(), "Debe existir al menos un pedido registrado");
    }
}
