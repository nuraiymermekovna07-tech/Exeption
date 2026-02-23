import java.util.Scanner;

import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BankCard bankCard = new BankCard("Message","Nuraiym", 5000.0);

        while (true) {

            getMenu();
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    try {
                        System.out.println("Введите сумму: ");
                        double amount = input.nextDouble();
                        input.nextLine();
                        bankCard.withdraw(amount);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (UnsufficentFundsExeption e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Баланс: " + bankCard.getBalance());
                    break;

                case 0:
                    System.out.println("Выход из программы");
                    return;

                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    public static void getMenu() {
        System.out.println("1. Снятие денег");
        System.out.println("2. Посмотреть баланс");
        System.out.println("0. Выход");
        System.out.println("Выберите действие:");
    }
}