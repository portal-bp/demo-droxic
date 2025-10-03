package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analyze")
public class TransactionController {

    private final TransactionAnalyzer transactionAnalyzer;

    public TransactionController(TransactionAnalyzer transactionAnalyzer) {
        this.transactionAnalyzer = transactionAnalyzer;
    }

    @PostMapping
    public ResponseEntity<TransactionSummary> analyze(@RequestBody List<Transaction> transactions) {
        try {
            TransactionSummary summary = transactionAnalyzer.analyze(transactions);
            return ResponseEntity.ok(summary);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (TransactionProcessingException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
