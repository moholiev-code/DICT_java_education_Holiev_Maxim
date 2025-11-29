import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write how many ml of water the coffee machine has:");
        int availableWater = scanner.nextInt();
        System.out.println("Write how many ml of milk the coffee machine has:");
        int availableMilk = scanner.nextInt();
        System.out.println("Write how many grams of coffee beans the coffee machine has:");
        int availableCoffee = scanner.nextInt();
        System.out.println("Write how many cups of coffee you will need:");
        int cupsNeeded = scanner.nextInt();

        int maxCupsWater = availableWater / 200;
        int maxCupsMilk = availableMilk / 50;
        int maxCupsCoffee = availableCoffee / 15;

        int maxCupsPossible = Math.min(maxCupsWater, Math.min(maxCupsMilk, maxCupsCoffee));

        if (cupsNeeded == 0) {
            System.out.println("Yes, I can make that amount of coffee");
        } else if (maxCupsPossible == cupsNeeded) {
            System.out.println("Yes, I can make that amount of coffee");
        } else if (maxCupsPossible > cupsNeeded) {
            System.out.println("Yes, I can make that amount of coffee (and even " + (maxCupsPossible - cupsNeeded) + " more than that)");
        } else {
            System.out.println("No, I can make only " + maxCupsPossible + " cups of coffee");
        }
    }
}