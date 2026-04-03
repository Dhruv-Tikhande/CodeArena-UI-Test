import org.openqa.selenium.By;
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

        driver.findElement(By.name("email")).sendKeys("user@codearena.com");
        driver.findElement(By.name("password")).sendKeys("user123");

        driver.findElement(By.tagName("button")).click();

        Thread.sleep(2000); 

        String currentUrl = driver.getCurrentUrl();
        boolean isSuccess = currentUrl.contains("problems") || currentUrl.contains("dashboard");
        
        Assert.assertTrue(isSuccess, "Login failed! Did not redirect to dashboard or problems page.");

        driver.quit();
    }
}