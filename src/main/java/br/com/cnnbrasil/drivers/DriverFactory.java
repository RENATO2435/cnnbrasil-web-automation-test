
package br.com.cnnbrasil.drivers;

import br.com.cnnbrasil.config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final TestConfig CFG = ConfigFactory.create(TestConfig.class, System.getProperties());

    public static void start() {
        String browser = System.getProperty("browser", CFG.browser()).toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", String.valueOf(CFG.headless())));

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ff = new FirefoxOptions();
                if (headless) ff.addArguments("-headless");
                DRIVER.set(new FirefoxDriver(ff));
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions co = new ChromeOptions();
                if (headless) co.addArguments("--headless=new");
                co.addArguments("--window-size=1920,1080");
                DRIVER.set(new ChromeDriver(co));
                break;
        }
        getDriver().manage().deleteAllCookies();
        getDriver().manage().window().maximize();
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void stop() {
        WebDriver d = DRIVER.get();
        if (d != null) {
            d.quit();
            DRIVER.remove();
        }
    }
}
