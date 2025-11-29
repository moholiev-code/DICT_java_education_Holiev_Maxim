import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int water = 400;
        int milk = 540;
        int coffeeBeans = 120;
        int cups = 9;
        int money = 550;

        System.out.println("The coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(coffeeBeans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money");

        System.out.println("\nWrite action (buy, fill, take):");
        String action = scanner.next();

        if (action.equals("buy")) {
            System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino:");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: // espresso
                    water -= 250;
                    coffeeBeans -= 16;
                    money += 4;
                    cups--;
                    break;
                case 2: // latte
                    water -= 350;
                    milk -= 75;
                    coffeeBeans -= 20;
                    money += 7;
                    cups--;
                    break;
                case 3: // cappuccino
                    water -= 200;
                    milk -= 100;
                    coffeeBeans -= 12;
                    money += 6;
                    cups--;
                    break;
            }
        } else if (action.equals("fill")) {
            System.out.println("Write how many ml of water you want to add:");
            water += scanner.nextInt();
            System.out.println("Write how many ml of milk you want to add:");
            milk += scanner.nextInt();
            System.out.println("Write how many grams of coffee beans you want to add:");
            coffeeBeans += scanner.nextInt();
            System.out.println("Write how many disposable coffee cups you want to add:");
            cups += scanner.nextInt();
        } else if (action.equals("take")) {
            System.out.println("I gave you " + money);
            money = 0;
        }

        System.out.println("\nThe coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(coffeeBeans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money");
    }
}