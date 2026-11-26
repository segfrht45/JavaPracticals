package com.finance;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    private static final String CSV_URL = "https://informer.com.ua/dut/java/pr2.csv";

    public static void main(String[] args) {
        List<Transaction> transactions = TransactionCSVReader.readTransactions(CSV_URL);

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        String targetMonth = "12-2023";
        int count = TransactionAnalyzer.countTransactionsByMonth(transactions, targetMonth);
        TransactionReportGenerator.printTransactionsCountByMonth(targetMonth, count);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        LocalDate start = LocalDate.of(2023, 12, 1);
        LocalDate end = LocalDate.of(2023, 12, 31);
        Optional<Transaction> maxExpense = TransactionAnalyzer.findLargestExpenseInPeriod(transactions, start, end);
        Optional<Transaction> minExpense = TransactionAnalyzer.findSmallestExpenseInPeriod(transactions, start, end);
        TransactionReportGenerator.printPeriodMinMaxExpensesReport(start, end, maxExpense, minExpense);

        Map<String, Double> byCategory = TransactionAnalyzer.getExpensesByCategory(transactions);
        TransactionReportGenerator.printExpensesChartReport("Витрати за категоріями", byCategory);

        Map<String, Double> byMonth = TransactionAnalyzer.getExpensesByMonth(transactions);
        TransactionReportGenerator.printExpensesChartReport("Витрати за місяцями", byMonth);
    }
}