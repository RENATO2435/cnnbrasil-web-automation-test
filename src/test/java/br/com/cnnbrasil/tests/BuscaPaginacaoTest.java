package br.com.cnnbrasil.tests;

import br.com.cnnbrasil.hooks.BaseTest;
import br.com.cnnbrasil.pages.HomePage;
import br.com.cnnbrasil.pages.SearchResultsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Busca - Paginação e abertura de matéria")
@Tag("ui")
public class BuscaPaginacaoTest extends BaseTest {

    @Test
    @DisplayName("Buscar 'avião' > ir à página 2 > abrir a 3ª matéria e validar a página")
    void buscarEAbrirTerceiraMateriaDaPagina2() {
        new HomePage(driver)
                .open()
                .aceitarCookiesSeExistir();

        // 1) abrir busca e pesquisar
        new HomePage(driver).buscarPor("avião");

        // 2) pagina 2
        new SearchResultsPage(driver)
                .irParaPagina2()
                .abrirResultadoPorIndice(3);

        // 3) validação simples da página da matéria
        assertThat(driver.getTitle()).as("Título não deve estar vazio").isNotBlank();
        assertThat(driver.getCurrentUrl()).as("URL deve ser diferente da página de busca").doesNotContain("/?s=");
    }
}
