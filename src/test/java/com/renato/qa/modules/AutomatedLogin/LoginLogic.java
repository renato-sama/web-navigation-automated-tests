package com.renato.qa.modules.AutomatedLogin;

import com.renato.qa.modules.AutomatedLogin.LoginPage;

public class LoginLogic {

    private LoginPage loginPage;

    public LoginLogic(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public void preencherUsuario(String usuario) {
        loginPage.getUsernameInput().clear();
        loginPage.getUsernameInput().sendKeys(usuario);
    }

    public void preencherSenha(String senha) {
        loginPage.getPasswordInput().clear();
        loginPage.getPasswordInput().sendKeys(senha);
    }

    public void clicarLogin() {
        loginPage.getLoginButton().click();
    }
}
