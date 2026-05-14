public class Main {
    public static void main(String[] args) {
        int clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Операционная система не поддерживается");
        }
    }

    public static void task2(String[] args) {
        int clientOS1 = 1;
        int clientDeviceYear = 2015;
        if (clientOS1 == 0 && clientDeviceYear >= 2015) {
                System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS1 == 0 && clientDeviceYear < 2015) {
                System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS1 == 1 && clientDeviceYear >= 2015) {
                System.out.println("Установите версию приложения для Android по ссылке");
        } else if ( clientOS1 == 1 && clientDeviceYear < 2015){
                System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Операционная система не поддерживается");
        }
    }

    public static void task3(String[] args) {
        int year = 2021;
        if ((year > 1584) && (year % 4 == 0 || year % 400 == 0) && (year % 100 != 0)) {
            System.out.println("Год является високосным");
        } else {
            System.out.println("Год не является високосным");

        }
    }

    public static void task4(String[] args) {
        byte deliveryDistance = 95;
        byte deliveryTime = 1;
        if (deliveryDistance >= 0 && deliveryDistance < 20) {
            System.out.println("Потребуется дней:" + deliveryTime);
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("Потребуется дней:" + (deliveryTime + 1));
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            System.out.println("Потребуется дней:" + (deliveryTime + 2));
        } else {
            System.out.println("Доставки нет.");
        }
    }

    public static void task5(String[] args) {
        int monthNumber = 7;
        switch (monthNumber) {
            case 1, 2, 12:
                System.out.println("Зима!");
                break;
            case 3, 4, 5:
                System.out.println("Весна!");
                break;
            case 6, 7, 8:
                System.out.println("Лето!");
                break;
            case 9, 10, 11:
                System.out.println("Осень!");
                break;
            default:
                System.out.println("Такого месяца и сезона не существует!");
        }
    }
}