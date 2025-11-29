import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int water = 400;
        int milk = 540;
        int coffeeBeans = 120;
        int cups = 9;
        int money = 550;

        while (true) {
            System.out.println("\nWrite action (buy, fill, take, remaining, exit):");
            String action = scanner.next();

            if (action.equals("exit")) {
                break;
            } else if (action.equals("remaining")) {
                System.out.println("\nThe coffee machine has:");
                System.out.println(water + " of water");
                System.out.println(milk + " of milk");
                System.out.println(coffeeBeans + " of coffee beans");
                System.out.println(cups + " of disposable cups");
                System.out.println(money + " of money");
            } else if (action.equals("buy")) {
                System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back – to main menu:");
                String choice = scanner.next();
                if (choice.equals("back")) continue;

                int w = 0, m = 0, c = 0, cost = 0;
                switch (choice) {
                    case "1": w=250; m=0; c=16; cost=4; break;
                    case "2": w=350; m=75; c=20; cost=7; break;
                    case "3": w=200; m=100; c=12; cost=6; break;
                }

                if (water>=w && milk>=m && coffeeBeans>=c && cups>=1) {
                    System.out.println("I have enough resources, making you a coffee!");
                    water -= w;
                    milk -= m;
                    coffeeBeans -= c;
                    cups--;
                    money += cost;
                } else {
                    System.out.println("Sorry, not enough resources!");
                }

            } else if (action.equals("fill")) {
                System.out.println("Write how many ml of water do you want to add:");
                water += scanner.nextInt();
                System.out.println("Write how many ml of milk do you want to add:");
                milk += scanner.nextInt();
                System.out.println("Write how many grams of coffee beans do you want to add:");
                coffeeBeans += scanner.nextInt();
                System.out.println("Write how many disposable cups of coffee do you want to add:");
                cups += scanner.nextInt();
            } else if (action.equals("take")) {
                System.out.println("I gave you " + money);
                money = 0;
            }
        }
    }
}