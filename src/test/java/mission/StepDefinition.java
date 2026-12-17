package mission;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.Constants;
import utils.UniqueIdChecker;

public class StepDefinition {

	private Response response;
	private int totalUsers;
	private Set<Integer> userIds = new HashSet<>();

	WebDriver driver;
	HomePage homePage;
	CartPage cartPage;
	CheckoutPage checkoutPage;
	OverviewPage overviewPage;
	ProductsPage productsPage;

	@Given("^I am on the home page$")
	public void iAmOnTheHomePage() {
		WebDriver driver = DriverManager.getDriver();
		homePage = new HomePage(driver);
		homePage.openHomePage();
	}

	@And("I login in with the following details")
	public void iLoginWithDetails(io.cucumber.datatable.DataTable dataTable) {
		List<List<String>> data = dataTable.asLists();
		String userName = data.get(1).get(0);
		String password = data.get(1).get(1);
	    productsPage = homePage.login(userName, password);
	}

	@And("I add the following items to the basket")
	public void iAddItemsToBasket(DataTable dataTable) {

	    List<String> items = dataTable.asList();

	    for (String item : items) {
	        productsPage.addItemToBasket(item);
	    }
	}

	@And("I should see {int} items added to the shopping cart")
	public void iShouldSeeItemsInCart(int expectedCount) {
	    int actualCount = productsPage.getCartItemCount(); // Use ProductsPage to get cart item count
	    Assert.assertTrue(String.valueOf(actualCount).contains(String.valueOf(expectedCount)), 
	        "Cart item count does not contain the expected value!");
	}


	@And("I click on the shopping cart")
	public void iClickOnShoppingCart() {
		cartPage = productsPage.navigateToCart(); // Navigates to the CartPage
	}

	@And("I verify that the QTY count for each item should be {int}")
	public void theUserVerifiesTheCartContainsItems(int expectedItemCount) {
	    boolean isQuantityCorrect = cartPage.verifyItemCounts(); // Call the verifyItemCounts method
	    Assert.assertTrue(isQuantityCorrect, "Not all items have the expected quantity of " + expectedItemCount + "!");
	}


	@And("I remove the following item:")
	public void iRemoveTheFollowingItem(DataTable dataTable) {
		List<String> itemsToRemove = dataTable.asList(String.class); // Convert DataTable to List
		for (String item : itemsToRemove) {
			cartPage.removeItemFromCart(item); // Reuse the existing method
		}

	}

	@And("I click on the CHECKOUT button")
	public void iClickOnTheCheckoutButton() {
		checkoutPage = cartPage.navigateToCheckout(); // Reuse the existing method
	}

	@Given("I type {string} for First Name")
	public void iTypeFirstName(String firstName) {
	    checkoutPage.enterCheckoutDetails(firstName, null, null);
	}

	@Given("I type {string} for Last Name")
	public void iTypeLastName(String lastName) {
	    checkoutPage.enterCheckoutDetails(null, lastName, null);
	}

	@Given("I type {string} for ZIP\\/Postal Code")
	public void iTypeZipCode(String zipCode) {
	    checkoutPage.enterCheckoutDetails(null, null, zipCode);
	}

	@When("I click on the CONTINUE button")
	public void iClickOnTheContinueButton() {
		checkoutPage.clickContinueButton(); 
		overviewPage = new OverviewPage(DriverManager.getDriver());
	}

	@Then("Item total will be equal to the total of items on the list")
	public void itemTotalWillBeEqualToTheTotalOfItemsOnTheList() {

	    double expectedTotal = cartPage.getTotalItemsPrice();
	    boolean isTotalPriceCorrect = overviewPage.verifyTotalPrice(expectedTotal);
	    Assert.assertTrue(isTotalPriceCorrect,
	            "The total price displayed is incorrect.");
	}

	@And("a Tax rate of 8 % is applied to the total")
	public void aTaxRateOf8PercentIsAppliedToTheTotal() {

	    double itemTotal = overviewPage.getItemTotal();
	    double expectedTax = Math.round(itemTotal * 0.08 * 100.0) / 100.0;

	    boolean isTaxCorrect = overviewPage.verifyTax(expectedTax);

	    Assert.assertTrue(isTaxCorrect,
	            "The tax displayed is incorrect. Expected tax: " + expectedTax);
	
	}

	@Given("^I get the default list of users for on 1st page$")
	public void iGetTheDefaultListOfUsersForOn1stPage() {
		String baseUri = LoadProp.prop.getProperty("apiUrl");
		RestAssured.baseURI = baseUri;

		response = RestAssured.get(Constants.USER_ENDPOINT + "?page=1");
		Assert.assertEquals(response.getStatusCode(), 200, "Failed to fetch the default list of users!");

		totalUsers = response.jsonPath().getInt("total");
	}

	@When("I get the list of all users within every page")
	public void iGetTheListOfAllUsers() {
		int totalPages = response.jsonPath().getInt("total_pages");

		for (int page = 1; page <= totalPages; page++) {
			response = RestAssured.get(Constants.USER_ENDPOINT + "?page=" + page);
			Assert.assertEquals(response.getStatusCode(), 200, "Failed to fetch users on page " + page);

			List<Integer> ids = response.jsonPath().getList("data.id", Integer.class);
			userIds.addAll(ids);
		}
	}

	@Then("I should see total users count equals the number of user ids")
	public void iShouldMatchTotalCount() {
		Assert.assertEquals(userIds.size(), totalUsers,
				"Total users count does not match the number of unique user IDs!");
	}

	@Given("I make a search for user {int}")
	public void iMakeASearchForUser(int sUserID) {
		String baseUri = LoadProp.prop.getProperty("apiUrl");
		RestAssured.baseURI = baseUri;

		response = RestAssured.get(Constants.USER_ENDPOINT + "/" + sUserID);
	}

	@Then("I should see the following user data")
	public void IShouldSeeFollowingUserData(io.cucumber.datatable.DataTable dataTable) {
		// Extract expected data from the DataTable
		String expectedFirstName = dataTable.cell(1, 0);
		String expectedEmail = dataTable.cell(1, 1);

		String actualFirstName = response.jsonPath().getString("data.first_name");
		String actualEmail = response.jsonPath().getString("data.email");

		// Validate the data
		Assert.assertEquals(response.getStatusCode(), 200, "Failed to fetch the user data!");
		Assert.assertEquals(actualFirstName, expectedFirstName, "First name does not match!");
		Assert.assertEquals(actualEmail, expectedEmail, "Email does not match!");
	}

	@Then("I receive error code {int} in response")
	public void iReceiveErrorCodeInResponse(int responseCode) {
		Assert.assertEquals(response.getStatusCode(), responseCode, "Unexpected status code received!");
	}

	@Given("I create a user with following {word} and {word}")
	public void iCreateUserWithFollowing(String sUsername, String sJob) {
		String baseUri = LoadProp.prop.getProperty("apiUrl");
		RestAssured.baseURI = baseUri;

		// Create request body
		String requestBody = "{" + "\"name\":\"" + sUsername + "\"," + "\"job\":\"" + sJob + "\"" + "}";

		// Send POST request
		response = RestAssured.given().header("Content-Type", "application/json").body(requestBody)
				.post(Constants.USER_ENDPOINT);

		Assert.assertEquals(response.getStatusCode(), 201, "Failed to create the user!");
	}

	@Then("response should contain the following data")
	public void iReceiveErrorCodeInResponse(io.cucumber.datatable.DataTable dataTable) {
		// Extract expected data from the DataTable
		List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

		for (Map<String, String> row : rows) {
			String expectedName = row.get("name");
			String expectedJob = row.get("job");

			// Validate response fields
			String actualName = response.jsonPath().getString("name");
			String actualJob = response.jsonPath().getString("job");
			String id = response.jsonPath().getString("id");
			String createdAt = response.jsonPath().getString("createdAt");

			Assert.assertEquals(actualName, expectedName, "Name does not match!");
			Assert.assertEquals(actualJob, expectedJob, "Job does not match!");
			Assert.assertNotNull(id, "ID is missing in the response!");
			Assert.assertNotNull(createdAt, "createdAt is missing in the response!");
		}
	}

	@Given("I login successfully with the following data")
	public void iLoginSuccessfullyWithTheFollowingData(io.cucumber.datatable.DataTable dataTable) {
		// Extract email and password from the DataTable
		String email = dataTable.cell(1, 0);
		String password = dataTable.cell(1, 1);

		// Send POST request to login endpoint
		String baseUri = LoadProp.prop.getProperty("apiUrl");
		RestAssured.baseURI = baseUri;
		response = RestAssured.given().contentType("application/json")
				.body("{\"email\": \"" + email + "\", \"password\": \"" + password + "\"}").when().post("/api/login");
	}

	@Given("I login unsuccessfully with the following data")
	public void iLoginSuccesfullyWithFollowingData(io.cucumber.datatable.DataTable dataTable) {
		String email = dataTable.cell(1, 0);
		String password = dataTable.cell(1, 1);

		// Send POST request to login endpoint
		String baseUri = LoadProp.prop.getProperty("apiUrl");
		RestAssured.baseURI = baseUri;
		response = RestAssured.given().contentType("application/json")
				.body("{\"email\": \"" + email + "\", \"password\": \"" + password + "\"}").when().post("/api/login");
	}

	@Given("^I wait for the user list to load$")
	public Response iWaitForTheUserListToLoad() {
		String baseUri = LoadProp.prop.getProperty("apiUrl");

		// Set the Base URI
		RestAssured.baseURI = baseUri;

		// Perform the GET request
		response = RestAssured.get(Constants.DELAYED_USERS_ENDPOINT);

		// Assert that the response status code is 200
		Assert.assertEquals(200, response.getStatusCode(), "Failed to load the user list!");
		return response;
	}

	@Then("I should see that every user has a unique id")
	public void iShouldSeeThatEveryUserHasAUniqueID() throws IOException {
	    List<String> userIds = response.jsonPath().getList("data.id", String.class);
	    System.out.println("User IDs: " + userIds); // Debugging: Print user IDs
	    boolean areIdsUnique = UniqueIdChecker.areUserIDsUnique(userIds);
	    Assert.assertTrue(areIdsUnique, "Not all user IDs are unique!");
	}


	@Then("I should get a response code of {int}")
	public void iShouldGetAResponseCode(int expectedStatusCode) {
	    int actualStatusCode = response.getStatusCode(); // Assuming 'response' is the API response object
	    Assert.assertEquals(actualStatusCode, expectedStatusCode, "Unexpected response code!");
	}



	@And("^I should see the following response message:$")
	public void iShouldSeeTheFollowingResponseMessage(io.cucumber.datatable.DataTable dataTable) {
		// Extract expected error message from the DataTable
		String expectedErrorMessage = dataTable.cell(0, 0);

		// Assert the response body contains the expected error message
		String actualErrorMessage = response.jsonPath().getString("error");
		Assert.assertEquals(expectedErrorMessage, actualErrorMessage);
	}
}
