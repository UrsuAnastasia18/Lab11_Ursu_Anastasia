import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AspGovMdTest {

    WebDriver driver;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        options.addArguments(
                "user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) " +
                        "AppleWebKit/537.36 (KHTML, like Gecko) " +
                        "Chrome/120.0.0.0 Safari/537.36"
        );

        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    void AspGovMd_shouldLoadHomePageAndFindMenuItems() {
        System.out.println("Accesez pagina ASP...");

        driver.get("https://www.asp.gov.md/ro");

        try { Thread.sleep(3000); } catch (InterruptedException ignored) {}

        String url = driver.getCurrentUrl();
        assertTrue(url.contains("asp.gov.md"), "Pagina ASP nu s-a încărcat!");

        System.out.println("✓ Pagina ASP s-a încărcat cu succes!");

        WebElement body = driver.findElement(By.tagName("body"));
        assertTrue(body.isDisplayed(), "Body nu este afișat!");

        System.out.println("✓ Body afișat!");

        List<WebElement> menuItems = driver.findElements(By.cssSelector("ul.menu li a, nav a"));
        assertFalse(menuItems.isEmpty(), "Nu s-au găsit elemente de meniu!");

        System.out.println("✓ Găsite " + menuItems.size() + " elemente în meniu.");

        int count = 0;
        for (WebElement item : menuItems) {
            String text = item.getText().trim();
            if (!text.isEmpty() && count < 3) {
                System.out.println("  Meniu " + (count + 1) + ": " + text);
                count++;
            }
        }

        System.out.println("\n✓✓✓ TEST ASP.GOV.MD PASSED ✓✓✓");
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            driver.quit();
        }
    }
}