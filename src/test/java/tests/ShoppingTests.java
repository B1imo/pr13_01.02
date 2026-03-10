package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class ShoppingTests extends BaseTest {

    @Test
    public void addItemToCart_shouldAppearInCart() {
        LoginPage loginPage = new LoginPage(driver, wait);
        InventoryPage inventoryPage = new InventoryPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);

        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(inventoryPage.isOpened(), "Не открылась страница товаров после логина");

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeTextOrEmpty(), "1", "Ожидали счётчик корзины = 1");

        inventoryPage.openCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("/cart.html"), "Ожидали переход на /cart.html");

        Assert.assertEquals(cartPage.getFirstItemName(), "Sauce Labs Backpack",
                "Ожидали, что в корзине будет Sauce Labs Backpack");
    }

    @Test
    public void checkout_shouldFinishWithThankYou() {
        LoginPage loginPage = new LoginPage(driver, wait);
        InventoryPage inventoryPage = new InventoryPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);
        CheckoutInformationPage infoPage = new CheckoutInformationPage(driver, wait);
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver, wait);
        CheckoutCompletePage completePage = new CheckoutCompletePage(driver, wait);

        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(inventoryPage.isOpened(), "Не открылась страница товаров после логина");

        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        cartPage.checkout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-one.html"),
                "Ожидали checkout-step-one.html");

        infoPage.fillAndContinue("Ivan", "Ivanov", "10115");
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-two.html"),
                "Ожидали checkout-step-two.html (overview)");

        overviewPage.finish();
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-complete.html"),
                "Ожидали checkout-complete.html");

        Assert.assertEquals(completePage.getCompleteHeaderText(), "Thank you for your order!",
                "Ожидали текст 'Thank you for your order!'");
    }
}