package com.example.demo;

import java.util.Map;
import java.util.Objects;

/**
 * Represents a summary of a list of transactions.
 *
 * @param totalTransactionCount The total number of transactions.
 * @param totalTransactionValue The sum of all transaction amounts.
 * @param totalValuePerUser     A map of userId to the sum of their transaction amounts.
 * @param countPerCategory      A map of category to the count of transactions in that category.
 */
public final class TransactionSummary {
    private final long totalTransactionCount;
    private final double totalTransactionValue;

    private final Map<String, Double> totalValuePerUser;
    private final Map<String, Long> countPerCategory;


    TransactionSummary(
            long totalTransactionCount,
            double totalTransactionValue,
            Map<String, Double> totalValuePerUser,
            Map<String, Long> countPerCategory) {
        this.totalTransactionCount = totalTransactionCount;
        this.totalTransactionValue = totalTransactionValue;
        this.totalValuePerUser = totalValuePerUser;
        this.countPerCategory = countPerCategory;
    }

    public long getTotalTransactionCount() {
        return totalTransactionCount;
    }

    public double getTotalTransactionValue() {
        return totalTransactionValue;
    }


    public Map<String, Double> getTotalValuePerUser() {
        return totalValuePerUser;
    }

    public Map<String, Long> getCountPerCategory() {
        return countPerCategory;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (TransactionSummary) obj;
        return this.totalTransactionCount == that.totalTransactionCount &&
                Double.doubleToLongBits(this.totalTransactionValue) == Double.doubleToLongBits(that.totalTransactionValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalTransactionCount, totalTransactionValue);
    }

    @Override
    public String toString() {
        return "TransactionSummary[" +
                "totalTransactionCount=" + totalTransactionCount + ", " +
                "totalTransactionValue=" + totalTransactionValue + ']';
    }
}