import java.util.Scanner;

public class CoffeeMachine {

    private int water = 400;
    private int milk = 540;
    private int coffeeBeans = 120;
    private int cups = 9;
    private int money = 550;
    private String state = "waiting";

    public void processInput(String input) {
        Scanner scanner = new Scanner(System.in);
        switch (state) {
            case "waiting":
                switch (input) {
                    case "buy": state="choosingCoffee"; break;
                    case "fill": state="fillingWater"; break;
                    case "take":
                        System.out.println("I gave you " + money);
                        money=0;
                        break;
                    case "remaining":
                        printStatus();
                        break;
                    case "exit": state="exit"; break;
                }
                break;
            case "choosingCoffee":
                int w=0, m=0, c=0, cost=0;
                switch (input) {
                    case "1": w=250; m=0; c=16; cost=4; break;
                    case "2": w=350; m=75; c=20; cost=7; break;
                    case "3": w=200; m=100; c=12; cost=6; break;
                    case "back": state="waiting"; return;
                }
                if (water>=w && milk>=m && coffeeBeans>=c && cups>=1) {
                    System.out.println("I have enough resources, making you a coffee!");
                    water -= w; milk -= m; coffeeBeans -= c; cups--; money += cost;
                } else {
                    System.out.println("Sorry, not enough resources!");
                }
                state="waiting";
                break;
            case "fillingWater":
                water += Integer.parseInt(input);
                state="fillingMilk";
                break;
            case "fillingMilk":
                milk += Integer.parseInt(input);
                state="fillingBeans";
                break;
            case "fillingBeans":
                coffeeBeans += Integer.parseInt(input);
                state="fillingCups";
                break;
            case "fillingCups":
                cups += Integer.parseInt(input);
                state="waiting";
                break;
        }
    }

    private void printStatus() {
        System.out.println("The coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(coffeeBeans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money");
    }

    public boolean isExit() {
        return state.equals("exit");
    }

    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();
        Scanner scanner = new Scanner(System.in);
        while (!machine.isExit()) {
            System.out.println("\nWrite action (buy, fill, take, remaining, exit):");
            machine.processInput(scanner.next());
        }
    }
}