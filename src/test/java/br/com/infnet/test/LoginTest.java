package br.com.infnet.test;

import br.com.infnet.core.BaseTest;
import br.com.infnet.pages.LoginPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    @Test
    void loginDeveFuncionar() {
        LoginPage loginPage = new LoginPage(driver).abrir()
                .preencherUsuario("student")
                .prencherSenha("Password123")
                .clicarLogin();

        assertEquals("https://practicetestautomation.com/logged-in-successfully/",
                driver.getCurrentUrl());

        String resultMessage = loginPage.getMensagemSucesso();
        assertTrue(resultMessage.contains("You successfully logged in!"));

        loginPage.clicarLogout();

        assertEquals("https://practicetestautomation.com/practice-test-login/",
                driver.getCurrentUrl());
    }

    @Test
    void loginDeveFalharUserErrado() {
        LoginPage loginPage = new LoginPage(driver).abrir()
                .preencherUsuario("incorrectUser")
                .prencherSenha("Password123")
                .clicarLogin();

        String resultMessage = loginPage.getMensagemErro();

        assertEquals("Your username is invalid!", resultMessage);
    }

    @Test
    void loginDeveFalharSenhaErrada() {
        LoginPage loginPage = new LoginPage(driver).abrir()
                .preencherUsuario("student")
                .prencherSenha("incorrectPassword")
                .clicarLogin();

        String resultMessage = loginPage.getMensagemErro();

        assertEquals("Your password is invalid!", resultMessage);
    }
}
