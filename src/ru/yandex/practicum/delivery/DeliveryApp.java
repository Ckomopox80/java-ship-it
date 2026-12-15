package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackableParcels = new ArrayList<>();
    private static final int MAX_BOX_WEIGHT = 10;
    private static final ParcelBox<StandardParcel> standardBox = new ParcelBox<>(MAX_BOX_WEIGHT);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(MAX_BOX_WEIGHT);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(MAX_BOX_WEIGHT);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();

            if (!scanner.hasNextLine()) {
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Неверный выбор.");
                continue;
            }

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    updateTracking();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить статус отслеживаемых посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");

        int type = readInt("Ваш выбор: ");
        if (type < 1 || type > 3) {
            System.out.println("Неверный тип посылки.");
            return;
        }

        String description = readLine("Описание посылки: ");
        int weight = readInt("Вес посылки: ");
        String deliveryAddress = readLine("Адрес доставки: ");
        int sendDay = readInt("День отправки: ");

        switch (type) {
            case 1:
                StandardParcel standard = new StandardParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(standard);
                standardBox.addParcel(standard);
                break;
            case 2:
                FragileParcel fragile = new FragileParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(fragile);
                fragileBox.addParcel(fragile);
                trackableParcels.add(fragile);
                break;
            case 3:
                int timeToLive = readInt("Срок хранения (дней): ");
                PerishableParcel perishable =
                        new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                allParcels.add(perishable);
                perishableBox.addParcel(perishable);
                break;
            default:
                return;
        }

        System.out.println("Посылка добавлена.");
    }

    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }

        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }

        System.out.println("Общая стоимость доставки: " + totalCost);
    }

    private static void updateTracking() {
        if (trackableParcels.isEmpty()) {
            System.out.println("Отслеживаемых посылок нет.");
            return;
        }

        String newLocation = readLine("Введите новое местоположение: ");
        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        System.out.println("Выберите тип коробки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");

        int type = readInt("Ваш выбор: ");
        switch (type) {
            case 1:
                printBox(standardBox.getAllParcels());
                break;
            case 2:
                printBox(fragileBox.getAllParcels());
                break;
            case 3:
                printBox(perishableBox.getAllParcels());
                break;
            default:
                System.out.println("Неверный тип коробки.");
        }
    }

    private static void printBox(List<? extends Parcel> parcels) {
        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }

        for (Parcel parcel : parcels) {
            System.out.println(parcel.getDescription());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
