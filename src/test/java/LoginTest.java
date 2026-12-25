import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utam.core.framework.consumer.UtamLoader;
import utam.core.framework.consumer.UtamLoaderConfig;
import utam.core.framework.consumer.UtamLoaderConfigImpl;
import utam.core.framework.consumer.UtamLoaderImpl;
import utam.pageobjects.pageobjects.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private UtamLoader loader;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        UtamLoaderConfig config = new UtamLoaderConfigImpl();
        loader = new UtamLoaderImpl(config, driver);

        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void shouldLoginSuccessfully() {
        LoginPage loginPage = loader.load(LoginPage.class);
        loginPage.getUsernameInput().setText("standard_user");
        loginPage.getPasswordInput().setText("secret_sauce");
        loginPage.getLoginButton().click();

        assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


