package br.com.cnnbrasil.pages;

import br.com.cnnbrasil.support.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        openBaseUrl();
        return this;
    }
    private final By btnLupa = By.xpath("//header//*[self::button or self::a][contains(@aria-label,'Buscar') or contains(@class,'search') or .//*[name()='svg']]");

    private final By inputBusca = By.xpath("//input[@type='search' or contains(@placeholder,'Buscar') or @name='q']");

    private final By linksMaisLidas = By.xpath("//*[@id='block2679630']//a");

    private final By linkAoVivo = By.xpath("//header//a[contains(@href,'/ao-vivo/')]");

    private final By btnAceitarCookies = By.xpath("//*[@id=\"onesignal-slidedown-cancel-button\"]");

    public void clicarAoVivo() {
        $(linkAoVivo).click();
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/ao-vivo"));
    }

    public HomePage aceitarCookiesSeExistir() {
        try {
            // tenta clicar em até ~2s, se existir
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(2))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(btnAceitarCookies))
                    .click();
        } catch (Exception ignored) {}
        return this;
    }

    /**
     * Clica diretamente na 8ª matéria do bloco "Mais Lidas"
     * (somente se já existir no DOM)
     */
    public void abrirOitavaMaisLidaDireto() {
        List<WebElement> links = driver.findElements(linksMaisLidas);

        if (links.size() < 8) {
            throw new IllegalStateException(
                    "Não foi possível localizar 8 matérias no bloco 'Mais Lidas'. Total encontrado: " + links.size()
            );
        }

        links.get(7).click(); // índice 0-based → 7 é a oitava matéria
    }

    // HomePage.java
    public void buscarPor(String termo) {
        $(btnLupa).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputBusca))
                .sendKeys(termo, Keys.ENTER);

        wait.until(d -> d.getCurrentUrl().contains("?search="));

        By resultados = By.xpath("/html/body/div[2]/div[1]/div/ul/li[3]/figure/figcaption/div/div/a");
        wait.until(ExpectedConditions.presenceOfElementLocated(resultados));
    }

}
