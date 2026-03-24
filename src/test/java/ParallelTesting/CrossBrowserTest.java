package ParallelTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CrossBrowserTest {
WebDriver driver;
@Test
public void executeSessionOne() {
	driver=new EdgeDriver();
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    testLoginFeature();
    driver.quit();
}
@Test
public void executeSessionTwo() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    testLoginFeature();
    driver.quit();
}
@Test
public void executeSessionThree() {
	driver=new FirefoxDriver();
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    testLoginFeature();
    driver.quit();
}
private void testLoginFeature() {
    driver.get("http://demo.guru99.com/V4/");
    
    // Login credentials for Guru99 demo
    driver.findElement(By.name("uid")).sendKeys("mngr26593");
    driver.findElement(By.name("password")).sendKeys("12!@");
    driver.findElement(By.name("btnLogin")).click();
    
    // Verify successful login with explicit wait and assertion
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("/html/body/table/tbody/tr/td/table/tbody/tr[3]/td")));
        
    String dashboardText = driver.findElement(By.xpath("/html/body/table/tbody/tr/td/table/tbody/tr[3]/td")).getText();
    Assert.assertTrue(dashboardText.contains("Manger Id : mngr26593"), 
                     "Login failed - Dashboard not displayed!");
}
}
