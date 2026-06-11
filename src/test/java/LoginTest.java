import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.Objects;

public class LoginTest {
    WebDriver driver;
    @BeforeSuite
    public void setup(){
        System.out.println("Setup done and Suite started");
    }

    @BeforeClass
    public void classSetup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        System.out.println("Class setup done");
    }

    @BeforeMethod
    public void navigateToLoginPage(){
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("Redirected to login page successfully");
    }

    @Test
    public void loginPage() throws InterruptedException {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);

        Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("dashboard"), "Login failed, not redirected to dashboard");
        System.out.println("Login successful, redirected to dashboard");


    }

    @Test
    public void logoutTest() throws InterruptedException {
        loginPage();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[@class='oxd-userdropdown-link' and text()='Logout']")).click();
        Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("login"), "Logout Failed" );
        System.out.println("Logout successful, redirected to login page");


    }
    @AfterMethod
    public void cleanCookies(){
//        driver.manage().deleteAllCookies();
        System.out.println("Cookies cleared after test method");
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
        System.out.println("Browser session closed");
    }

    @AfterSuite
    public void endSuite(){
        System.out.println("Test suite completed");
    }

}
