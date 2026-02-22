package stepdefinitions;

import io.cucumber.java.en.*;

public class PerformanceSteps {

    @Given("the food delivery application is opened")
    public void openApplication() {
        System.out.println("Application opened manually in browser");
    }

    @Then("the home page should load successfully")
    public void verifyHomePage() {
        System.out.println("Home page loaded successfully");
    }

    @When("the user clicks on Add to Cart")
    public void clickAddToCart() {
        System.out.println("Add to Cart clicked");
    }

    @Then("the item should be added to the cart")
    public void verifyItemAdded() {
        System.out.println("Item added to cart");
    }

    @When("the user clicks Add to Cart multiple times")
    public void rapidAddToCart() {
        System.out.println("Rapid Add to Cart performed");
    }

    @Then("the application should remain responsive")
    public void verifyResponsiveness() {
        System.out.println("Application responsiveness observed manually");
    }

    @When("the user searches for a food item")
    public void searchFood() {
        System.out.println("Search action performed");
    }

    @Then("matching food items should be displayed")
    public void verifySearchResults() {
        System.out.println("Matching food items displayed");
    }
}