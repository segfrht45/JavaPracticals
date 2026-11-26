package com.finance;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter MONTH_YEAR_FORMATTER = DateTimeFormatter.ofPattern("MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions) {
        if (transactions == null) {
            return 0.0;
        }
        double balance = 0.0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        if (transactions == null || monthYear == null) {
            return 0;
        }
        int count = 0;
        for (Transaction transaction : transactions) {
            LocalDate date = parseDate(transaction.getDate());
            if (date != null && date.format(MONTH_YEAR_FORMATTER).equals(monthYear.trim())) {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        if (transactions == null) {
            return List.of();
        }
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparingDouble(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    public static List<Transaction> filterExpensesByPeriod(List<Transaction> transactions,
                                                           LocalDate startDate,
                                                           LocalDate endDate) {
        if (transactions == null || startDate == null || endDate == null) {
            return List.of();
        }
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate date = parseDate(t.getDate());
                    return date != null && !date.isBefore(startDate) && !date.isAfter(endDate);
                })
                .collect(Collectors.toList());
    }

    public static Optional<Transaction> findLargestExpenseInPeriod(List<Transaction> transactions,
                                                                   LocalDate startDate,
                                                                   LocalDate endDate) {
        return filterExpensesByPeriod(transactions, startDate, endDate).stream()
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Optional<Transaction> findSmallestExpenseInPeriod(List<Transaction> transactions,
                                                                    LocalDate startDate,
                                                                    LocalDate endDate) {
        return filterExpensesByPeriod(transactions, startDate, endDate).stream()
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Map<String, Double> getExpensesByCategory(List<Transaction> transactions) {
        if (transactions == null) {
            return Map.of();
        }
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        Transaction::getDescription,
                        LinkedHashMap::new,
                        Collectors.summingDouble(t -> Math.abs(t.getAmount()))
                ));
    }
public static Map<String, Double> getExpensesByMonth(List<Transaction> transactions) {
        if (transactions == null) {
            return Map.of();
        }
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> parseDate(t.getDate()) != null)
                .collect(Collectors.groupingBy(
                        t -> parseDate(t.getDate()).format(MONTH_YEAR_FORMATTER),
                        LinkedHashMap::new,
                        Collectors.summingDouble(t -> Math.abs(t.getAmount()))
                ));
    }

    public static LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr.trim(), DATE_FORMATTER);
        } catch (Exception e) {
            return null;
        }
    }
}