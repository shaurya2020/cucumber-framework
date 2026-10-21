package steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCart {
	
	    WebDriver driver;
	    WebDriverWait wait;

	    @Given("user is on the SauceDemo login page")
	    public void user_is_on_login_page() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        driver.get("https://www.saucedemo.com/");
	    }

	    @When("user logs in with valid credentials")
	    public void user_logs_in() {
	    	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
	    }

	    @When("user adds {string} to the cart")
	    public void user_adds_product_to_cart(String product) {
	        String productId = product.toLowerCase().replace(" ", "-");

	        driver.findElement(By.id("add-to-cart-" + productId)).click();
	    }

	    @Then("the cart badge should display {string}")
	    public void verify_cart_badge(String expectedCount) {
	        String actualCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge"))).getText();

	        Assert.assertEquals(expectedCount, actualCount);
	    }

	    @When("user opens the shopping cart")
	    public void user_opens_shopping_cart() {
	        driver.findElement(By.className("shopping_cart_link")).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("cart_list")));
	    }

	    @Then("the cart should contain {string}")
	    public void verify_product_in_cart(String product) {
	        boolean isProductPresent = driver.findElements(By.xpath("//div[@class='inventory_item_name'"+ " and text()='" + product + "']")).size() > 0;

	        Assert.assertTrue(isProductPresent);

	        driver.quit();
	    }
	}

