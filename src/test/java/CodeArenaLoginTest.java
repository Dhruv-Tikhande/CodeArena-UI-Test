import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CodeArenaLoginTest {

    @Test
    public void validLoginTest() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("http://localhost:3000/login");

        // Use the default credentials
        driver.findElement(By.name("email")).sendKeys("user@codearena.com");
        
        // Type password and press ENTER
        driver.findElement(By.name("password")).sendKeys("user123", Keys.RETURN);

        // Wait 4 seconds for the backend to process the login
        Thread.sleep(4000); 

        // Check if we made it to the dashboard or problems page
        String currentUrl = driver.getCurrentUrl();
        boolean isSuccess = currentUrl.contains("problems") || currentUrl.contains("dashboard");
        
        Assert.assertTrue(isSuccess, "Login failed! Current URL is: " + currentUrl);

        driver.quit();
    }
}