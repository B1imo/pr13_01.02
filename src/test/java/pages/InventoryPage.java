package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By title = By.cssSelector(".title"); // "Products"

    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isOpened() {
        return wait.until(ExpectedConditions.urlContains("/inventory.html"));
    }

    public String getTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }
    private final By cartLink = By.cssSelector(".shopping_cart_link");
private final By cartBadge = By.cssSelector(".shopping_cart_badge");


private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
public void addBackpackToCart() {
    wait.until(ExpectedConditions.elementToBeClickable(addBackpack)).click();
}

public void openCart() {
    wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
}

public String getCartBadgeTextOrEmpty() {
    if (driver.findElements(cartBadge).isEmpty()) return "";
    return driver.findElement(cartBadge).getText();
}
}