
package br.com.cnnbrasil.tests;

import br.com.cnnbrasil.hooks.BaseTest;
import br.com.cnnbrasil.pages.HomePage;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Smoke - Abertura da Home")
public class OpenHomeTest extends BaseTest {

    @Test
    @DisplayName("Abrir a baseUrl e permanecer no domínio configurado")
    void shouldOpenBaseUrl() {
        HomePage home = new HomePage(driver).open();
        String url = home.currentUrl();
        Assertions.assertThat(url).startsWith(System.getProperty("baseUrl", home.cfg.baseUrl()));
    }
}
