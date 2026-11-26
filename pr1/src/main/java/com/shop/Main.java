package com.shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Product> catalog = new ArrayList<>();
    private static final List<Order> orderHistory = new ArrayList<>();
    private static final Cart cart = new Cart();

    public static void main(String[] args) {
        initSampleData();
        runMenu();
    }

    private static void initSampleData() {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        catalog.add(new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics));
        catalog.add(new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones));
        catalog.add(new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories));
    }

    private static void runMenu() {
        while (true) {
            printMenu();
            int choice = readInt("Ваш вибір: ");

            switch (choice) {
                case 1 -> printCatalog(catalog);
                case 2 -> handleSearch();
                case 3 -> handleAddToCart();
                case 4 -> handleRemoveFromCart();
                case 5 -> printCart();
                case 6 -> handleCheckout();
                case 7 -> printOrderHistory();
                case 0 -> {
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                }
                default -> System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== МЕНЮ МАГАЗИНУ ===");
        System.out.println("1 - Переглянути список товарів");
        System.out.println("2 - Пошук товару за назвою або категорією");
        System.out.println("3 - Додати товар до кошика");
        System.out.println("4 - Видалити товар з кошика");
        System.out.println("5 - Переглянути кошик");
        System.out.println("6 - Зробити замовлення");
        System.out.println("7 - Історія замовлень");
        System.out.println("0 - Вийти");
    }

    private static void printCatalog(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Товарів не знайдено.");
            return;
        }
        System.out.println("\n--- Список товарів ---");
        for (Product product : products) {
            System.out.printf("ID: %d | %s | Категорія: %s | Ціна: %.2f грн | %s%n",
                    product.getId(),
                    product.getName(),
                    product.getCategory() != null ? product.getCategory().getName() : "Без категорії",
                    product.getPrice(),
                    product.getDescription());
        }
    }

    private static void handleSearch() {
        scanner.nextLine(); // очистка буфера після nextInt()
        System.out.print("Введіть назву або категорію для пошуку: ");
        String query = scanner.nextLine().trim().toLowerCase();

        List<Product> found = new ArrayList<>();
        for (Product product : catalog) {
            String name = product.getName().toLowerCase();
            String categoryName = product.getCategory() != null
                    ? product.getCategory().getName().toLowerCase()
                    : "";

            if (name.contains(query) || categoryName.contains(query)) {
                found.add(product);
            }
        }
        printCatalog(found);
    }

    private static void handleAddToCart() {
        int id = readInt("Введіть ID товару для додавання до кошика: ");
        Product product = findProductById(id);
         if (product == null) {
            System.out.println("Товар з таким ID не знайдено.");
            return;
        }
        cart.addProduct(product);
        System.out.println("Додано до кошика: " + product.getName());
    }

    private static void handleRemoveFromCart() {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній.");
            return;
        }
        int id = readInt("Введіть ID товару для видалення з кошика: ");
        if (cart.removeProductById(id)) {
            System.out.println("Товар видалено з кошика.");
        } else {
            System.out.println("Такого товару немає у кошику.");
        }
    }

    private static void printCart() {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній.");
            return;
        }
        printCatalog(cart.getProducts());
        System.out.printf("Загальна вартість: %.2f грн%n", cart.getTotalPrice());
    }

    private static void handleCheckout() {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
            return;
        }
        Order order = new Order(cart);
        orderHistory.add(order);
        cart.clear();

        System.out.println("\nЗамовлення оформлено!");
        System.out.printf("Товарів у замовленні: %d | Сума: %.2f грн | Статус: %s%n",
                order.getProducts().size(),
                order.getTotalPrice(),
                order.getStatus());
    }

    private static void printOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println("Історія замовлень порожня.");
            return;
        }
        System.out.println("\n--- Історія замовлень ---");
        for (int i = 0; i < orderHistory.size(); i++) {
            Order order = orderHistory.get(i);
            System.out.printf("%d. Товарів: %d | Сума: %.2f грн | Статус: %s%n",
                    i + 1,
                    order.getProducts().size(),
                    order.getTotalPrice(),
                    order.getStatus());
        }
    }

    private static Product findProductById(int id) {
        for (Product product : catalog) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Введіть ціле число!");
            scanner.next();
        }
    }
}