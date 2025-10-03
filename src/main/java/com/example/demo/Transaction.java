package com.example.demo;

import java.util.Objects;

/**
 * Represents a single financial transaction.
 *
 * @param transactionId A unique ID for the transaction.
 * @param amount        The value of the transaction.
 * @param userId        The ID of the user who made the transaction.
 * @param category      The category of the transaction (e.g., "Groceries", "Dining").
 */
public final class Transaction {
    private final String transactionId;
    private final Double amount;
    private final String userId;
    private final String category;

    Transaction(String transactionId, double amount, String userId, String category) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.userId = userId;
        this.category = category;
    }

    public String transactionId() {
        return transactionId;
    }

    public Double amount() {
        return amount;
    }

    public String userId() {
        return userId;
    }

    public String category() {
        return category;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Transaction) obj;
        return Objects.equals(this.transactionId, that.transactionId) &&
                Double.doubleToLongBits(this.amount) == Double.doubleToLongBits(that.amount) &&
                Objects.equals(this.userId, that.userId) &&
                Objects.equals(this.category, that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId, amount, userId, category);
    }

    @Override
    public String toString() {
        return "Transaction[" +
                "transactionId=" + transactionId + ", " +
                "amount=" + amount + ", " +
                "userId=" + userId + ", " +
                "category=" + category + ']';
    }

}