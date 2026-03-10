package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void positiveLogin_standardUser() {
        LoginPage loginPage = new LoginPage(driver, wait);
        InventoryPage inventoryPage = new InventoryPage(driver, wait);

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isOpened(), "Ожидали переход на /inventory.html после логина");
        Assert.assertEquals(inventoryPage.getTitleText(), "Products", "Ожидали заголовок страницы Products");
    }

    @Test
    public void negativeLogin_lockedOutUser() {
        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login("locked_out_user", "secret_sauce");

        String err = loginPage.getErrorText();
        Assert.assertTrue(err.contains("Epic sadface"), "Ожидали сообщение об ошибке Epic sadface..., получили: " + err);
    }
}