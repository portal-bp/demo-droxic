package com.example.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyList;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TransactionAnalyzer transactionAnalyzer;


    // A valid JSON request body for the happy path test.
    private static final String VALID_REQUEST_JSON = """
            [
                { "transactionId": "t1", "amount": 100.0, "userId": "user1", "category": "Groceries" },
                { "transactionId": "t2", "amount": 50.0, "userId": "user2", "category": "Dining" },
                { "transactionId": "t3", "amount": 150.0, "userId": "user1", "category": "Groceries" }
            ]
            """;

    // A valid JSON request but not valid values
    private static final String INVALID_VALUES_REQUEST_JSON = """
            [
                { "transactionId": "t1", "amount": null, "userId": "user1", "category": "Groceries" },
                { "transactionId": "t2", "amount": null, "userId": "user2", "category": "Dining" },
                { "transactionId": "t3", "amount": null, "userId": "user1", "category": "Groceries" }
            ]
            """;


    // The expected JSON response body for the happy path test.
    private static final String EXPECTED_SUCCESS_RESPONSE_JSON = """
            {
                "totalTransactionCount": 3,
                "totalTransactionValue": 300.0,
                "totalValuePerUser": {
                    "user1": 250.0,
                    "user2": 50.0
                },
                "countPerCategory": {
                    "Groceries": 2,
                    "Dining": 1
                }
            }
            """;

    // A malformed JSON request body for the 400 test.
    private static final String MALFORMED_REQUEST_JSON = """
            [
                { "transactionId": "t1", "amount": 100.0, "userId": "user1", "category": "Groceries" },
                { "transactionId": "t2", "amount": 50.0, "userId": "user2", "category": "Dining"
            ]
            """; // Missing closing brace

    @Test
    void verifyReturn200() throws Exception {
        // Prepare the expected summary
        TransactionSummary summary = new TransactionSummary(
                3,
                300.0,
                Map.of("user1", 250.0, "user2", 50.0),
                Map.of("Groceries", 2L, "Dining", 1L)
        );

        when(transactionAnalyzer.analyze(org.mockito.ArgumentMatchers.anyList())).thenReturn(summary);

        mockMvc.perform(post("/analyze")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_REQUEST_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalTransactionCount").value(3))
                .andExpect(jsonPath("$.totalTransactionValue").value(300.0))
                .andExpect(jsonPath("$.totalValuePerUser.user1").value(250.0))
                .andExpect(jsonPath("$.totalValuePerUser.user2").value(50.0))
                .andExpect(jsonPath("$.countPerCategory.Groceries").value(2))
                .andExpect(jsonPath("$.countPerCategory.Dining").value(1));
    }

    @Test
    void verifyReturn400() throws Exception {
        mockMvc.perform(post("/analyze")
                .contentType(MediaType.APPLICATION_JSON)
                .content(MALFORMED_REQUEST_JSON))
                .andExpect(status().isBadRequest());
    }


    @Test
    void verifyReturn500() throws Exception {
        when(transactionAnalyzer.analyze(org.mockito.ArgumentMatchers.anyList()))
                .thenThrow(new TransactionProcessingException("Transaction amount cannot be null"));
        mockMvc.perform(post("/analyze")
                .contentType(MediaType.APPLICATION_JSON)
                .content(INVALID_VALUES_REQUEST_JSON))
                .andExpect(status().isInternalServerError());
    }

}