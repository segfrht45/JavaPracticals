package com.finance;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {
        List<Transaction> sample = List.of(
                new Transaction("01-01-2023", 100.0, "Дохід"),
                new Transaction("02-01-2023", -50.0, "Витрата"),
                new Transaction("03-01-2023", 150.0, "Дохід")
        );

        double result = TransactionAnalyzer.calculateTotalBalance(sample);
        assertEquals(200.0, result, 0.001);
    }

    @Test
    void testCountTransactionsByMonth() {
        List<Transaction> sample = List.of(
                new Transaction("01-02-2023", 50.0, "Дохід"),
                new Transaction("15-02-2023", -20.0, "Витрата"),
                new Transaction("05-03-2023", 100.0, "Дохід")
        );

        assertEquals(2, TransactionAnalyzer.countTransactionsByMonth(sample, "02-2023"));
        assertEquals(1, TransactionAnalyzer.countTransactionsByMonth(sample, "03-2023"));
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> sample = List.of(
                new Transaction("01-12-2023", 5000.0, "Зарплата"),
                new Transaction("02-12-2023", -300.0, "Кава"),
                new Transaction("03-12-2023", -2500.0, "Одяг"),
                new Transaction("04-12-2023", -900.0, "Продукти")
        );

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(sample);
        assertEquals(3, top.size());
        assertEquals(-2500.0, top.get(0).getAmount(), 0.001);
        assertEquals(-900.0, top.get(1).getAmount(), 0.001);
        assertEquals(-300.0, top.get(2).getAmount(), 0.001);
    }

    @Test
    void testReadTransactionsFromUrl() {
        List<Transaction> transactions = TransactionCSVReader.readTransactions("https://informer.com.ua/dut/java/pr2.csv");
        assertFalse(transactions.isEmpty());
    }
}