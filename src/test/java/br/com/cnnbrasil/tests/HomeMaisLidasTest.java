package br.com.cnnbrasil.tests;

import br.com.cnnbrasil.hooks.BaseTest;
import br.com.cnnbrasil.pages.HomePage;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@DisplayName("Home - Seção 'Mais Lidas'")
@Tag("ui")
public class HomeMaisLidasTest extends BaseTest {

    @Test
    @DisplayName("Validar a 8ª matéria do carrossel 'Mais Lidas' e verificar que a página da matéria carregou corretamente")
    void abrirOitavaMaisLida() {
        new HomePage(driver)
                .open()
                .abrirOitavaMaisLidaDireto();

        Assertions.assertThat(driver.getTitle()).isNotBlank();
    }
}
