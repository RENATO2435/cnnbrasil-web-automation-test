package br.com.cnnbrasil.tests;

import br.com.cnnbrasil.hooks.BaseTest;
import br.com.cnnbrasil.pages.HomePage;
import br.com.cnnbrasil.pages.LivePage;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@DisplayName("Ao Vivo - Shorts")
@Tag("ui")
class AoVivoShortsTest extends BaseTest {

    @Test
    @DisplayName("Abrir página 'Ao vivo' > clicar em um Short e validar que o vídeo foi aberto")
    void deveAbrirShortsEValidarVideo() {
        new HomePage(driver)
                .open()
                .aceitarCookiesSeExistir()
                .clicarAoVivo();


        LivePage live = new LivePage(driver).abrirPrimeiroShort();

        assertThat(live.videoAberto())
                .as("Deve abrir modal ou player (iframe/video) ou navegar para URL de vídeo/short")
                .isTrue();

    }
}
