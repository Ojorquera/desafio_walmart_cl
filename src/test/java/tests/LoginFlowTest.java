package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.AccountPage;

public class LoginFlowTest extends BaseTest {

    @Test(description = "Validar login de usuario existente")
    public void loginExistingUser() {
        LoginPage login = new LoginPage(driver, wait).open();
        AccountPage account = login.login("qa.existing2@example.com", "Passw0rd!");

        // Validar que la página cargue
        Assert.assertTrue(account.isAccountHeaderVisible(), "Página de cuenta debe estar visible");
        Assert.assertTrue(account.isCartVisible(), "Carrito debe estar visible");
    }
}
