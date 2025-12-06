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
public class HerbMdTest {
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
        // user-agent real pentru a evita treat-as-bot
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
    void HerbMd_shouldLoadHomePageAndFindMenuItems() {
        System.out.println("Accesez pagina Herb.md...");
        driver.get("https://herb.md/");
        // așteptăm 2 secunde să se încarce page builder-ul
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        // Verificăm URL-ul
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("herb.md"), "Pagina Herb.md nu s-a încărcat!");
        System.out.println("✓ Pagina Herb.md s-a încărcat cu succes!");
        // Verificăm body-ul
        WebElement body = driver.findElement(By.tagName("body"));
        assertTrue(body.isDisplayed(), "Body-ul paginii nu este afișat!");
        System.out.println("✓ Body afișat!");
        // Căutăm elementele din meniul principal
        List<WebElement> menuItems = driver.findElements(
                By.cssSelector("nav a, ul.menu a, .header__menu a")
        );
        assertFalse(menuItems.isEmpty(), "Nu s-au găsit elemente de meniu!");
        System.out.println("✓ Găsite " + menuItems.size() + " elemente în meniu.");
        // Afișăm primele 3 item-uri din meniu
        int count = 0;
        for (WebElement item : menuItems) {
            String text = item.getText().trim();
            if (!text.isEmpty() && count < 3) {
                System.out.println("  Meniu " + (count + 1) + ": " + text);
                count++;
            }
        }
        System.out.println("\n✓✓✓ TEST HERB.MD PASSED ✓✓✓");
    }
    @AfterEach
    public void teardown() {
        if (driver != null) {
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            driver.quit();
        }
    }
}