package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.LoginPage;

public class UpdateProfileTest extends BaseTest {

    @Test(description = "Validar actualización de datos de usuario registrado")
    public void updateProfile() {
        LoginPage login = new LoginPage(driver, wait).open();
        AccountPage account = login.login("qa.existing2@example.com", "Passw0rd!");

        account.goToEditAccount();
        account.updateProfile("Juan", "Actualizado", "912345679");
        Assert.assertEquals(account.getFirstName(), "Juan", "Nombre actualizado correctamente");

        account.saveChanges();

        Assert.assertTrue(account.isUpdateSuccessVisible(), "Debe mostrarse mensaje de éxito tras actualizar datos");
    }
}
