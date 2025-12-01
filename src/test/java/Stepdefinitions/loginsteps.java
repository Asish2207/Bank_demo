package Stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverManager;

import java.time.Duration;

public class loginsteps {

    private final WebDriver driver = DriverManager.getDriver();
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 

    @Given("ParaBank site is opened")
    public void para_bank_site_is_opened() {
        
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[value='Log In']")));
        System.out.println("ParaBank site opened successfully");
    }

    @When("I login with {string} and {string}")
    public void i_login_with_and(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys(username);

        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys(password);

        driver.findElement(By.cssSelector("input[value='Log In']")).click();
        System.out.println(username);
    }

    @Then("i should login with {string}")
    public void i_should_login_with(String expectedResult) {
        if ("success".equalsIgnoreCase(expectedResult)) {
            
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Accounts Overview']")));
            Assert.assertTrue(driver.getTitle().contains("ParaBank"), "Title should contain 'ParaBank'");
            System.out.println("Login successful ");
        } else {
            
            boolean errorDisplayed = false;
            try {
                errorDisplayed = wait.until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")),
                        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message")),
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'The username and password could not be verified.')]"))
                )) != null;
            } catch (Exception e) {
                errorDisplayed = false;
            }
            Assert.assertTrue(errorDisplayed, "Error message should be displayed for failed login");
            System.out.println("Login failed as expected ");
        }
    }
}
