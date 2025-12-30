package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PasswordRecoveryPage;

public class  PasswordRecoveryTest extends BaseTest {

    @Test(description = "Validar recuperación de contraseña de usuario registrado")
    public void recoverPassword() {
        LoginPage login = new LoginPage(driver, wait).open();
        PasswordRecoveryPage recovery = login.goToForgottenPassword();
        recovery.submitEmail("qa.existing2@example.com");

        Assert.assertTrue(recovery.isConfirmationMessageVisible(),
                "Debe mostrarse mensaje de confirmación de recuperación de contraseña");
    }
}
