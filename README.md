# Shopping Cart and Checkout Automation

This project automates the shopping cart and checkout process using Cucumber with TestNG. It includes step definitions for verifying cart items, entering checkout details, validating totals and taxes, and testing APIs.

## Project Structure

- **Features**: Located in `src/test/resources/features`, these files define the Gherkin scenarios for the shopping cart and checkout process.
- **Step Definitions**: Implemented in Java, these are located in the `mission` package.
- **Runner Class**: The `RunnerTest` class in `src/test/java/mission/RunnerTest.java` executes the Cucumber tests.
- **API Tests**: API test cases are implemented using REST Assured.

## Key Features

1. **Cart Verification**:
   - Verifies the number of items added to the shopping cart.
   - Example step: `And I should see 3 items added to the shopping cart`.

2. **Checkout Details**:
   - Combines First Name, Last Name, and ZIP/Postal Code entry into a single step.
   - Example step: `And I type "FirstName" for First Name, "LastName" for Last Name, and "EC1A 9JU" for ZIP/Postal Code`.

3. **Price and Tax Validation**:
   - Validates the item total matches the sum of items.
   - Ensures an 8% tax rate is applied.
   - Example steps:
     - `Then Item total will be equal to the total of items on the list`.
     - `And a Tax rate of 8 % is applied to the total`.

4. **API Testing**:
   - Verifies the functionality of APIs using REST Assured.
   - Example APIs:
     - **Login API**: Validates successful and unsuccessful login attempts.
     - **Product API**: Fetches product details and validates the response.
   - **Issue**: The unsuccessful login API is returning a `200` status code instead of `400`, causing the test case to fail. This needs to be fixed on the API side.

## How to Run

1. Clone the repository.
2. Ensure you have Java, Maven, and TestNG installed.
3. Run the tests using the following command:
