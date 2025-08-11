package br.com.cnnbrasil.pages;

import br.com.cnnbrasil.support.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchResultsPage extends BasePage {

    // Link/controle para ir à página 2 (primeira ocorrência)
    private final By pag2 = By.xpath(
            "/html/body/div[2]/div[1]/div/div[2]/div/a[3]"
    );

    // Fallback de navegação: "Próxima"/"Next"
    private final By proxima = By.xpath(
            "/html/body/div[2]/div[1]/div/div[2]/div/a[3]"
    );

    // Itens de resultado (links com título)
    private final By itensResultado = By.xpath(
            "/html/body/*/*/div/ul/*/figure/figcaption/div/div/a"
    );

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    /** Vai para a página 2 dos resultados (cobre /pagina/2, /page/2 e ?page=2). */
    public SearchResultsPage irParaPagina2() {

        String urlAntes = driver.getCurrentUrl();

        // Tenta clicar diretamente no "2"
        try {
            $(pag2).click();
        } catch (Exception e) {
            // Fallback: clica em "Próxima"
            $(proxima).click();
        }

        // Aguarda qualquer formato conhecido de página 2
        wait.until(d -> {
            String u = d.getCurrentUrl();
            return !u.equals(urlAntes) &&
                    (u.contains("page=2") || u.contains("/page/2") || u.contains("/pagina/2"));
        });

        return this;
    }

    /** Abre o resultado de índice 1-based (ex.: 3 = terceira matéria). */
    public void abrirResultadoPorIndice(int indice1Base) {
        List<WebElement> links = driver.findElements(itensResultado);
        if (indice1Base < 1 || links.size() < indice1Base) {
            throw new IllegalStateException("Não há " + indice1Base + " resultados. Total encontrado: " + links.size());
        }
        WebElement alvo = links.get(indice1Base - 1);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", alvo);
        alvo.click();
    }
}
