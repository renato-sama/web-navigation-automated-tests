package com.renato.qa.modules.AutomatedLogin;
import com.renato.qa.modules.AutomatedLogin.LoginLogic;
import com.renato.qa.modules.AutomatedLogin.LoginPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.Assert.assertTrue;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private LoginLogic loginLogic;

    @Dado("que o usuário está na página de login")
    public void abrirPaginaLogin() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        loginPage = new LoginPage(driver);
        loginLogic = new LoginLogic(loginPage);

        assertTrue(loginPage.isPageLoaded());
    }

    @Quando("ele preencher o campo {string} com {string}")
    public void preencherCampo(String campo, String valor) {
        if (campo.equalsIgnoreCase("username")) {
            loginLogic.preencherUsuario(valor);
        } else if (campo.equalsIgnoreCase("password")) {
            loginLogic.preencherSenha(valor);
        }
    }

    @Quando("clicar no botão de login")
    public void clicarBotaoLogin() {
        loginLogic.clicarLogin();
    }

    @Então("ele deve ser redirecionado para a página segura")
    public void verificarRedirecionamento() {
        assertTrue(driver.getCurrentUrl().contains("/secure"));
        driver.quit();
    }
}
