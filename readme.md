# Java Coding Exercise: User Transaction Analyzer

## Objective

This exercise is divided into two parts. The first part focuses on core Java logic and testing. The second part, which is a follow-up, focuses on exposing that logic via a REST API using Spring Boot.

## Part 1: Core Logic and Unit Tests

Your initial task is to implement the `analyze` method in the `TransactionAnalyzerImpl` class and provide a comprehensive suite of unit tests in `TransactionAnalyzerTest.java`.

Following a Test-Driven Development (TDD) approach is encouraged as a best practice, but not strictly required. The main goal is to have a working implementation that is fully validated by your tests.

### The Task

**1. Implement the Service**

In `src/main/java/com/example/TransactionAnalyzerImpl.java`, complete the implementation of the `analyze` method. The method should accept a list of `Transaction` objects and return a `TransactionSummary` object containing the following calculations:

* **Total transaction count:** The total number of transactions in the input list.

* **Total transaction value:** The sum of the `amount` of all transactions.

* **Total value aggregated per user:** A map where each key is a `userId` and the value is the sum of transaction amounts for that user.

* **Total count aggregated per category:** A map where each key is a `category` and the value is the total number of transactions in that category.

> **Note:** You can complete this using any standard Java approach (e.g., loops). Using the Java Streams API is encouraged if you are familiar with it.

**2. Write the Unit Tests**

In `src/test/java/com/example/TransactionAnalyzerTest.java`, write JUnit 5 tests to cover the following scenarios and verify your implementation is correct:

* **Happy Path:** Test with a typical list of transactions to ensure all calculations are correct.

* **Edge Case (Empty List):** Test with an empty list of transactions. The method should return a valid `TransactionSummary` with all values being zero or empty.

* **Edge Case (Null Input):** Test with a `null` input. The method should throw an `IllegalArgumentException`.

---

## Part 2: Expose as a REST API (Follow-up)

If you complete Part 1 with time to spare, your next task is to expose the analyzer's functionality as a REST endpoint.

### The Task

**3. Create a REST Endpoint**

Create a new `TransactionController.java` file in the `com.example.demo` package. This class should:

* Be a Spring `@RestController`.

* Depend on the `TransactionAnalyzer` service (use dependency injection).

* Expose a single `POST` endpoint at the path `/analyze`.

* The endpoint should accept a JSON array of `Transaction` objects in the request body.

* It should call the `TransactionAnalyzer` service's `analyze` method with the input data.

* **Handle successful requests** by returning the `TransactionSummary` object as a JSON response with a `200 OK` status.

* **Handle invalid input** gracefully (e.g., a malformed JSON body) by returning a `400 Bad Request` status.

* **(Bonus)** You can also create a test file, `TransactionControllerTest.java`, to write integration tests covering the following scenarios:

    * A `200 OK` for a successful request.

    * A `400 Bad Request` for malformed input.

    * A `500 Internal Server Error` when the service layer throws an unexpected exception.