package com.finance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        URL url = toUrl(filePath);
        if (url == null) {
            return transactions;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(url.openStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                Transaction transaction = parseLine(line);
                if (transaction != null) {
                    transactions.add(transaction);
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
        return transactions;
    }

    private static URL toUrl(String filePath) {
        try {
            return new URL(filePath);
        } catch (IOException e) {
            System.out.println("Некоректний шлях/URL: " + filePath);
            return null;
        }
    }

    private static Transaction parseLine(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }
        String[] values = line.split(",");
        if (values.length < 3) {
            return null;
        }
        try {
            String date = values[0].trim();
            double amount = Double.parseDouble(values[1].trim());
            String description = values[2].trim();
            return new Transaction(date, amount, description);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}