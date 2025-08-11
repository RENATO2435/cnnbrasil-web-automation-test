
package br.com.cnnbrasil.hooks;

import br.com.cnnbrasil.config.TestConfig;
import br.com.cnnbrasil.drivers.DriverFactory;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {
    protected WebDriver driver;
    protected final TestConfig cfg = ConfigFactory.create(TestConfig.class, System.getProperties());

    @BeforeEach
    void setUp() {
        DriverFactory.start();
        driver = DriverFactory.getDriver();
    }

    @AfterEach
    void tearDown() {
        DriverFactory.stop();
    }
}
