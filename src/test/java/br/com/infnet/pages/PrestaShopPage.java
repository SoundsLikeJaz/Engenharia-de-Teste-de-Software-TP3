package br.com.infnet.pages;

import br.com.infnet.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class PrestaShopPage extends BasePage {
    private static final String URL = "https://demo.prestashop.com/#/en/front";

    private static final By logo = By.id("_desktop_logo");
    private static final By products = By.cssSelector("div.thumbnail-top > a");
    private static final By addToCart = By.xpath("//button[@data-button-action='add-to-cart']");
    private static final By cartQuantity = By.cssSelector("#_desktop_cart > div > div > a > span.cart-products-count");
    private static final By continueShoppingButton = By.cssSelector("#blockcart-modal > div > div > div.modal-body > div > div.col-md-7 > div > div > button");

    private static final By signInButton = By.cssSelector("#_desktop_user_info > div > a");
    private static final By createAccountButton = By.cssSelector("#content > div > a");
    private static final By socialTitleRadio = By.xpath("//*[@id=\"customer-form\"]/div/div[1]/div[1]/label");
    private static final By firstNameInput = By.id("field-firstname");
    private static final By surnameInput = By.id("field-lastname");
    private static final By emailInput = By.id("field-email");
    private static final By passwordInput = By.id("field-password");
    private static final By birthdayInput = By.id("field-birthday");
    private static final By agreeWithTermsReq = By.xpath("//input[@name='psgdpr']/ancestor::label[1]");
    private static final By customerPrivacyReq = By.xpath("//input[@name='customer_privacy']/ancestor::label[1]");
    private static final By saveAccountButton = By.cssSelector("#customer-form > footer > button");
    private static final By mainUserName = By.cssSelector("#_desktop_user_info > div > a.account > span");

    private static final By contactUsLink = By.cssSelector("#contact-link > a");
    private static final By subjectSelect = By.id("id_contact");
    private static final By emailContactUsInput = By.id("email");
    private static final By contactFormTextArea = By.id("contactform-message");
    private static final By contactFormButton = By.xpath("//*[@id=\"content\"]/section/form/footer/input[3]");
    private static final By mensagemResultado = By.xpath("//*[@id=\"content\"]/section/form/div/ul/li");

    public PrestaShopPage(WebDriver driver) {
        super(driver);
    }

    public PrestaShopPage voltarAoInicio() {
        click(logo);
        return this;
    }

    public PrestaShopPage abrir() {
        driver.get(URL);
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("framelive"));
        return this;
    }

    public PrestaShopPage clicarItem(int index) {
        click($$(products).get(index));
        return this;
    }

    public PrestaShopPage adicionarAoCarrinho() throws InterruptedException {
        Thread.sleep(3000);
        // Não consegui identificar o que seria essa coisa que leva esse tempinho para carregar
        // mas o teste não funciona de jeito nenhum sem essa pausa. O modal só não abre.
        // Suponho que parte do JS demore esse tempo para terminar de carregar.
        click(addToCart);
        return this;
    }

    public PrestaShopPage fecharModal() {
        click(continueShoppingButton);
        return this;
    }

    public int getQuantidadeCarrinho() {
        String text = $(cartQuantity).getText();
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public PrestaShopPage acessarSignIn() {
        click(signInButton);
        return this;
    }

    public PrestaShopPage acessarSignUp() {
        click(createAccountButton);
        return this;
    }

    public PrestaShopPage escolherSocialTitle(int index) {
        click($$(socialTitleRadio).get(index));
        return this;
    }

    public PrestaShopPage preencherPrimeiroNome(String nome) {
        type(firstNameInput, nome);
        return this;
    }

    public PrestaShopPage preencherSobrenome(String nome) {
        type(surnameInput, nome);
        return this;
    }

    public PrestaShopPage preencherEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public PrestaShopPage preencherSenha(String senha) {
        type(passwordInput, senha);
        return this;
    }

    public PrestaShopPage preencherAniversario(String aniversario) {
        type(birthdayInput, aniversario);
        return this;
    }

    public PrestaShopPage checkCheckboxsObrigatorios() {
        click(agreeWithTermsReq);
        click(customerPrivacyReq);
        return this;
    }

    public PrestaShopPage criarConta() {
        click(saveAccountButton);
        return this;
    }

    public String nomeDoUsuarioLogado() {
        return $(mainUserName).getText();
    }

    public PrestaShopPage acessarFormularioContato() {
        click(contactUsLink);
        return this;
    }

    public PrestaShopPage selecionarAssunto(int index) {
        new Select($(subjectSelect)).selectByIndex(index);
        return this;
    }

    public PrestaShopPage preencherEmailContato(String email) {
        type(emailContactUsInput, email);
        return this;
    }

    public PrestaShopPage preencherMensagemContato(String mensagem) {
        type(contactFormTextArea, mensagem);
        return this;
    }

    public PrestaShopPage enviarMensagemContato() {
        click(contactFormButton);
        return this;
    }

    public String mensagemResultadoContactUs() {
        return $(mensagemResultado).getText();
    }
}
