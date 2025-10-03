package com.example.demo;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.util.AssertionErrors.assertEquals;
import static org.springframework.test.util.AssertionErrors.assertTrue;

public class TransactionAnalyzerTest {

    private final TransactionAnalyzer analyzer = new TransactionAnalyzerImpl();

    @Test
    void verifyTransactionCount() {
        TransactionSummary transactionSummary = analyzer.analyze(List.of(new Transaction("5", 10, "1", "1")));

        assert transactionSummary.getTotalTransactionCount() == 1;
        assertEquals("What was expected", 1L, transactionSummary.getTotalTransactionCount());
    }

    @Test
    void verifyCorrectSummary() {

        List<Transaction> transactions = List.of(
                new Transaction("1", 200.0, "1", "cat2"),
                new Transaction("2", 150.5, "2", "cat1"),
                new Transaction("3", 400.0, "1", "cat2"),
                new Transaction("4", 500.0, "2", "cat1")
        );

        TransactionSummary transactionSummary = analyzer.analyze(transactions);


        assertEquals("What was expected", 4L, transactionSummary.getTotalTransactionCount());
        assertEquals("What was expected", 1250.5, transactionSummary.getTotalTransactionValue());

        assertEquals("What was expected", 600.0, transactionSummary.getTotalValuePerUser().get("1"));
        assertEquals("What was expected", 650.5, transactionSummary.getTotalValuePerUser().get("2"));
        assertEquals("What was expected", 2L, transactionSummary.getCountPerCategory().get("cat2"));
        assertEquals("What was expected", 2L, transactionSummary.getCountPerCategory().get("cat1"));
    }

    @Test
    void verifyEmptyTransactions() {
        List<Transaction> transactions = Collections.emptyList();

        TransactionSummary summary = analyzer.analyze(transactions);

        assertEquals("What was expected",0L, summary.getTotalTransactionCount());
        assertEquals("What was expected", 0.0, summary.getTotalTransactionValue());
        assertTrue("What was expected", summary.getTotalValuePerUser().isEmpty());
        assertTrue("What was expected", summary.getCountPerCategory().isEmpty());
    }

    @Test
    void verifyThrowException() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.analyze(null));
    }
}
