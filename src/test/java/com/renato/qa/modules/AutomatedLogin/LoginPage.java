package com.renato.qa.modules.AutomatedLogin;

import com.renato.qa.interfaces.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;

public class LoginPage implements PageObject {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button.radius")
    private WebElement loginButton;

    @Override
    public boolean isPageLoaded() {
        return usernameInput.isDisplayed() && passwordInput.isDisplayed();
    }

    public WebElement getUsernameInput() { return usernameInput; }
    public WebElement getPasswordInput() { return passwordInput; }
    public WebElement getLoginButton() { return loginButton; }
}
