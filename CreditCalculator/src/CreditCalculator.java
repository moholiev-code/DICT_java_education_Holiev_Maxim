import java.util.*;

public class CreditCalculator {

    public static void main(String[] args) {
        CreditCalculator calculator = new CreditCalculator();
        calculator.Interactive();
    }

    public void Interactive() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the loan principal:");
        double principal = scanner.nextDouble();

        System.out.println("What do you want to calculate?");
        System.out.println("type \"m\" – for number of monthly payments,");
        System.out.println("type \"p\" – for the monthly payment:");
        String choice = scanner.next();

        if (choice.equals("m")) {
            System.out.println("Enter the monthly payment:");
            double monthlyPayment = scanner.nextDouble();

            int months = (int) Math.ceil(principal / monthlyPayment);

            if (months == 1) {
                System.out.println("It will take 1 month to repay the loan");
            } else {
                System.out.println("It will take " + months + " months to repay the loan");
            }

        } else if (choice.equals("p")) {
            System.out.println("Enter the number of months:");
            int months = scanner.nextInt();

            double monthlyPayment = Math.ceil(principal / months);

            System.out.println("Your monthly payment = " + (int) monthlyPayment);
        }
    }
}