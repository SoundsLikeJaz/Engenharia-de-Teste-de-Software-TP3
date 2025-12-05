package br.com.infnet.pages;

import br.com.infnet.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final String URL = "https://practicetestautomation.com/practice-test-login/";

    private final By user = By.id("username");
    private final By password = By.id("password");
    private final By btn  = By.id("submit");
    private final By sucessMessage = By.cssSelector("#loop-container > div > article > div.post-content > p" +
            ".has-text-align-center > strong");
    private final By errorMessage = By.cssSelector("#error");
    private final By logoutBtn = By.cssSelector("#loop-container > div > article > div.post-content > div > div > div" +
            " > a");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage abrir() {
        driver.get(URL);
        return this;
    }

    public LoginPage preencherUsuario(String usuario) {
        type(user, usuario);
        return this;
    }

    public LoginPage prencherSenha(String senha) {
        type(password, senha);
        return this;
    }

    public LoginPage clicarLogin() {
        click(btn);
        return this;
    }

    public LoginPage clicarLogout() {
        click(logoutBtn);
        return this;
    }

    public String getMensagemSucesso() {
        return $(sucessMessage).getText();
    }

    public String getMensagemErro() {
        return $(errorMessage).getText();
    }
}
