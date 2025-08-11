package br.com.cnnbrasil.pages;

import br.com.cnnbrasil.support.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class LivePage extends BasePage {

    private final By secShorts = By.xpath("//section[.//h2[contains(translate(normalize-space(.),'SHORTS','shorts'),'shorts')]]");
    private final By primeiroShortClicavel = By.xpath("/html/body/*/div[5]/div/div/section/div/div/div[1]/div/div/*/picture/img");
    private final By modalVideo = By.xpath("//*[@role='dialog' or contains(@class,'modal')][.//video or .//iframe]");
    private final By iframeVideo = By.xpath("//iframe[contains(@src,'youtube') or contains(@src,'embed') or contains(@src,'video')]");
    private final By videoTag   = By.xpath("//video");

    public LivePage(WebDriver driver) { super(driver); }

    public LivePage abrirPrimeiroShort() {
        WebElement section = $(secShorts);

        // tenta seu seletor “primeiroShortClicavel” dentro da seção
        WebElement alvo = section.findElement(primeiroShortClicavel);

        // se o alvo for uma IMG ou estiver abaixo de overlay, pegue o <a>/<button> ancestral da IMG
        By linkOuBotaoDoShort = By.xpath("/html/body/section[2]/div[5]//section/div/div/div[1]/div//../picture//../div");
        try {
            // se o “alvo” não for clicável, troca para o link/botão ancestral
            if (!alvo.isDisplayed() || !alvo.isEnabled() || "img".equalsIgnoreCase(alvo.getTagName())) {
                alvo = section.findElement(linkOuBotaoDoShort);
            }
        } catch (NoSuchElementException ignored) { /* segue com o alvo original */ }

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", alvo);

        // guarda janelas e URL antes do clique
        Set<String> antes = driver.getWindowHandles();
        String urlAntes = driver.getCurrentUrl();

        try {
            alvo.click();
        } catch (ElementClickInterceptedException e) {
            // fallback: JS click (ícone <path> do play costuma interceptar)
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", alvo);
        }

        // se abriu nova aba, troca
        new WebDriverWait(driver, Duration.ofSeconds(2)).until(d -> {
            Set<String> depois = driver.getWindowHandles();
            if (depois.size() > antes.size()) {
                depois.removeAll(antes);
                driver.switchTo().window(depois.iterator().next());
            }
            return true;
        });

        // se navegou, espera a URL mudar (quando não é player inline)
        try {
            new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.not(ExpectedConditions.urlToBe(urlAntes)));
        } catch (TimeoutException ignored) { /* pode ser inline */ }

        return this;
    }

    /** Mantém sua regra: modal OU iframe OU <video> OU fallback por URL típica. */
    public boolean videoAberto() {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(cfg.timeout()));

        try { w.until(ExpectedConditions.visibilityOfElementLocated(modalVideo)); return true; } catch (Exception ignored) {}
        try { w.until(ExpectedConditions.visibilityOfElementLocated(iframeVideo)); return true; } catch (Exception ignored) {}
        try { w.until(ExpectedConditions.visibilityOfElementLocated(videoTag));   return true; } catch (Exception ignored) {}

        String url = driver.getCurrentUrl();
        return url.contains("youtube.com") || url.contains("/short");
    }
}
