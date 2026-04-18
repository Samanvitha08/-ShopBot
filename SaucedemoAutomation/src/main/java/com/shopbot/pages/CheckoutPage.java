package com.shopbot.pages;

import com.shopbot.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends BasePage {

    // 🔹 Your Information Page
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    // 🔹 Overview Page
    @FindBy(css = ".inventory_item_name")
    private WebElement itemName;

    @FindBy(css = ".summary_total_label")
    private WebElement totalPrice;

    @FindBy(id = "finish")
    private WebElement finishButton;

    // 🔹 Complete Page
    @FindBy(css = ".complete-header")
    private WebElement successHeader;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // ✅ Fill only (no continue here)
    public void fillCustomerInformation(String firstName, String lastName, String postalCode) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);

        lastNameField.clear();
        lastNameField.sendKeys(lastName);

        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    // ✅ Separate continue
    public void clickContinue() {
        continueButton.click();
    }

    // ✅ Verify name BEFORE continue
    public String getEnteredFirstName() {
        return firstNameField.getAttribute("value");
    }

    // ✅ WAIT FIX (important)
    public String getItemNameInOverview() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(itemName));
        return itemName.getText();
    }

    public String getTotalPrice() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(totalPrice));
        return totalPrice.getText();
    }

    public void clickFinish() {
        finishButton.click();
    }

    public boolean isOrderSuccessful() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(successHeader));
        return successHeader.getText().toUpperCase().contains("THANK YOU");
    }
}