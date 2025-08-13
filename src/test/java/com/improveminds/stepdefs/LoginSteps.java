package com.improveminds.stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.improveminds.utils.DriverFactory;

public class LoginSteps {
    WebDriver driver = DriverFactory.getDriver();

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();
    }

    @Then("user should see the homepage")
    public void user_should_see_the_homepage() {
        String message = driver.findElement(By.id("flash")).getText();
        if (!message.contains("You logged into a secure area!")) {
            throw new AssertionError("Login failed");
        }
        DriverFactory.quitDriver();
    }
}
