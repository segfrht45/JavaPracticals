package com.finance;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {
    private static final double STAR_STEP_UAH = 1000.0;

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Загальний баланс: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.printf("Кількість транзакцій за %s: %d%n", monthYear, count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n--- 10 найбільших витрат ---");
        if (topExpenses == null || topExpenses.isEmpty()) {
            System.out.println("Витрат не знайдено.");
            return;
        }
        for (int i = 0; i < topExpenses.size(); i++) {
            Transaction expense = topExpenses.get(i);
            System.out.printf("%d. %s (%s): %.2f грн%n",
                    i + 1,
                    expense.getDescription(),
                    expense.getDate(),
                    expense.getAmount());
        }
    }

    public static void printPeriodMinMaxExpensesReport(LocalDate startDate,
                                                       LocalDate endDate,
                                                       Optional<Transaction> largest,
                                                       Optional<Transaction> smallest) {
        System.out.printf("%n--- Витрати за період з %s по %s ---%n", startDate, endDate);
        largest.ifPresentOrElse(
                t -> System.out.printf("Найбільша витрата: %s (%s) — %.2f грн%n",
                        t.getDescription(), t.getDate(), Math.abs(t.getAmount())),
                () -> System.out.println("Найбільша витрата: немає даних")
        );
        smallest.ifPresentOrElse(
                t -> System.out.printf("Найменша витрата: %s (%s) — %.2f грн%n",
                        t.getDescription(), t.getDate(), Math.abs(t.getAmount())),
                () -> System.out.println("Найменша витрата: немає даних")
        );
    }

    public static void printExpensesChartReport(String title, Map<String, Double> totals) {
        System.out.printf("%n--- %s (1 '*' = %.0f грн) ---%n", title, STAR_STEP_UAH);
        if (totals == null || totals.isEmpty()) {
            System.out.println("Даних для звіту немає.");
            return;
        }
        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            double amount = entry.getValue();
            int starsCount = Math.max(1, (int) Math.round(amount / STAR_STEP_UAH));
            String stars = "*".repeat(starsCount);
            System.out.printf("%-20s | %10.2f грн | %s%n", entry.getKey(), amount, stars);
        }
    }
}
