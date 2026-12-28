import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


//Я честно понятия не имею как у меня создалась вторая ветка репозитория, но случилось что случилось. В первый раз сдал проект
//именно в таком виде, но запушил её в ветку master вместо main
public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();
    private static ParcelBox<StandardParcel> standardParcelBox = new ParcelBox<>(40);
    private static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(60);
    private static ParcelBox<PerishableParcel>  perishableParcelBox = new ParcelBox<>(20);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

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
                    reportStatuses();
                    break;
                case 5:
                    showBoxInsides();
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
        System.out.println("4 — Трекинг отправления хрупких посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");
        int parcelTypeChoice = Integer.parseInt(scanner.nextLine());

        System.out.println("Укажите описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Укажите вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Укажите адрес назначения:");
        String address = scanner.nextLine();

        System.out.println("Укажите день отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());
        boolean isInBox;

        switch (parcelTypeChoice) {
            case 1:
                StandardParcel addedStandardParcel = new StandardParcel(description, weight, address, sendDay);
                isInBox = standardParcelBox.addParcel(addedStandardParcel);
                if (isInBox) {
                    allParcels.add(addedStandardParcel);
                }
                break;
            case 2:
                FragileParcel addedFragileParcel = new FragileParcel(description, weight, address, sendDay);
                isInBox = fragileParcelBox.addParcel(addedFragileParcel);
                if (isInBox) {
                    allParcels.add(addedFragileParcel);
                    trackableParcels.add(addedFragileParcel);
                }
                break;
            case 3:
                System.out.println("Укажите срок за который посылка испортится:");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel addedPerishableParcel = new PerishableParcel(description, weight, address, sendDay, timeToLive);
                isInBox = perishableParcelBox.addParcel(addedPerishableParcel);
                if (isInBox) {
                    allParcels.add(addedPerishableParcel);
                }
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for(Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for(Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех доставок: " + totalCost);
    }
    private static void reportStatuses() {
        // в задании прописано что нужно чтобы местоположение менялось для всех посылок
        for(Trackable parcel : trackableParcels) {
            System.out.println("Укажите новое местоположение:");
            String address = scanner.nextLine();
            parcel.reportStatus(address);
        }
    }
    private static void showBoxInsides() {
        System.out.println("Выберите тип коробки:");
        System.out.println("1 — Со стандартными посылками");
        System.out.println("2 — С хрупкими посылками");
        System.out.println("3 — Со скоропортящимися посылками");

        int boxTypeChoice = Integer.parseInt(scanner.nextLine());

        switch (boxTypeChoice) {
            case 1:
                System.out.println(standardParcelBox.getAllParcels());
                break;
            case 2:
                System.out.println(fragileParcelBox.getAllParcels());
                break;
            case 3:
                System.out.println(perishableParcelBox.getAllParcels());;
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

}
