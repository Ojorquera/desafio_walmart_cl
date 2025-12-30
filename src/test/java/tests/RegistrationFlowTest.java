// tests/RegistrationFlowTest.java
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;

import java.util.UUID;

public class RegistrationFlowTest extends BaseTest {

    @Test(description = "Validar registro de usuario nuevo")
    public void registerNewUser() {
        RegistrationPage reg = new RegistrationPage(driver, wait).open();
        String email = "qa." + UUID.randomUUID() + "@example.com";
        reg.register("Juan", "Tester", email, "912345678", "Passw0rd!");
        Assert.assertTrue(reg.isSuccess(), "El registro debe finalizar con éxito");
    }
}
