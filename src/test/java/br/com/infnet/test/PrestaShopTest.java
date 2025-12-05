package br.com.infnet.test;

import br.com.infnet.core.BaseTest;
import br.com.infnet.pages.PrestaShopPage;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class PrestaShopTest extends BaseTest {
    Faker faker = new Faker();

    @Test
    void deveAdicionarAoCarrinho() throws InterruptedException {
        PrestaShopPage prestaShopPage = new PrestaShopPage(driver).abrir()
                .clicarItem(0)
                .adicionarAoCarrinho()
                .fecharModal()
                .voltarAoInicio()
                .clicarItem(2)
                .adicionarAoCarrinho()
                .fecharModal();

        int qtdCarrinho = prestaShopPage.getQuantidadeCarrinho();

        assertEquals(2, qtdCarrinho);
    }

    @Test
    void deveCriarConta() {
        PrestaShopPage prestaShopPage = new PrestaShopPage(driver).abrir()
                .acessarSignIn()
                .acessarSignUp()
                .escolherSocialTitle(0)
                .preencherPrimeiroNome("Fulano")
                .preencherSobrenome("D'Tal")
                .preencherEmail(gerarEmailFalso())
                .preencherSenha("Senha12##")
                .preencherAniversario("05/05/2005")
                .checkCheckboxsObrigatorios()
                .criarConta();

        String usuario = prestaShopPage.nomeDoUsuarioLogado();

        assertNotNull(usuario);
    }

    @Test
    void deveEnviarMensagemContactUs() {
        PrestaShopPage prestaShopPage = new PrestaShopPage(driver).abrir()
                .acessarFormularioContato()
                .selecionarAssunto(0)
                .preencherEmailContato(gerarEmailFalso())
                .preencherMensagemContato("Mensagem enviada como teste.")
                .enviarMensagemContato();

        String retorno = prestaShopPage.mensagemResultadoContactUs();

        assertTrue(retorno.contains("successfully"));
    }

    private String gerarEmailFalso() {
        return faker.internet().emailAddress(UUID.randomUUID().toString());
    }
}
