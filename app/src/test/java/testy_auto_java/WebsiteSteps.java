package testy_auto_java;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;
import java.time.Duration;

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

    private void inputTextIntoNamedInput(String name, String text) {
        WebElement input = driver.findElement(By.name(name));
        input.clear();
        input.sendKeys(text);
    }

    @And("I input the login {string}")
    public void iInputTheLogin(String login) {
        inputTextIntoNamedInput("uid", login);
    }

    @And("I input the password {string}")
    public void iInputThePassword(String password) {
        inputTextIntoNamedInput("password", password);
    }

    @And("I click the login button")
    public void iClickTheLoginBtn() {
        driver.findElement(By.name("btnLogin")).click();
    }

    @Then("the page should be redirected")
    public void pageShouldBeRedirected() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.urlContains("manager/Managerhomepage.php"));
    }

    @And("I should see the welcome message")
    public void iShouldSeeWelcomeMsg() {
        String msg = driver.findElement(By.tagName("marquee")).getText().strip();
        assertTrue(msg.equals("Welcome To Manager's Page of Guru99 Bank"), "The welcome message was not displayed.");
    }

    @Then("failed login alert should be displayed")
    public void failedLoginAlertShouldBeDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();

        assertTrue(alertText.equals("User or Password is not valid"));
    }
}