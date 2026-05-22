package testy_auto_java;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebsiteSteps {

    private WebDriver driver;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I navigate to {string}")
    public void iNavigateTo(String url) {
        driver.get(url);
    }

    @When("the page loads")
    public void thePageLoads() {
        String title = driver.getTitle();
        assertTrue(title != null && !title.isEmpty());
    }

    @And("I input the login {string}")
    public void iInputTheLogin(String login) {
        WebElement input = driver.findElement(By.name("uid"));
        input.clear();
        input.sendKeys(login);
    }

    @And("I input the password {string}")
    public void iInputThePassword(String password) {
        WebElement input = driver.findElement(By.name("password"));
        input.clear();
        input.sendKeys(password);
    }

    private void Wait(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
        }
    }

    @And("I click the login button")
    public void iClickTheLoginBtn() {
        driver.findElement(By.name("btnLogin")).click();
        Wait(1000);
    }

    @Then("the page should be redirected")
    public void pageShouldBeRedirected() {
        String currUrl = driver.getCurrentUrl();
        assertTrue(currUrl.endsWith("manager/Managerhomepage.php"), "The login was not successful.");
    }

    @And("I should see the welcome message")
    public void iShouldSeeWelcomeMsg() {
        String msg = driver.findElement(By.tagName("marquee")).getText().strip();
        assertTrue(msg.equals("Welcome To Manager's Page of Guru99 Bank"), "The welcome message was not displayed.");
    }
}