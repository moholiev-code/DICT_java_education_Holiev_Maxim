import java.util.*;

public class CreditCalculator {

    public static void main(String[] args) {
        CreditCalculator calculator = new CreditCalculator();
        calculator.stage(args);
    }

    public void stage(String[] args) {

        if (args.length < 4) {
            System.out.println("Incorrect parameters");
            return;
        }

        String type = null;
        Integer principal = null;
        Integer payment = null;
        Integer periods = null;
        Double interest = null;

        for (String arg : args) {
            if (arg.startsWith("-type=")) {
                type = arg.substring("-type=".length());
            } else if (arg.startsWith("-principal=")) {
                principal = Integer.parseInt(arg.substring("-principal=".length()));
            } else if (arg.startsWith("-payment=")) {
                payment = Integer.parseInt(arg.substring("-payment=".length()));
            } else if (arg.startsWith("-periods=")) {
                periods = Integer.parseInt(arg.substring("-periods=".length()));
            } else if (arg.startsWith("-interest=")) {
                interest = Double.parseDouble(arg.substring("-interest=".length()));
            }
        }

        if (interest == null) {
            System.out.println("Incorrect parameters");
            return;
        }

        double i = interest / 100 / 12;

        if ("diff".equals(type)) {

            if (principal == null || periods == null || payment != null) {
                System.out.println("Incorrect parameters");
                return;
            }

            int total = 0;

            for (int m = 1; m <= periods; m++) {
                int diff = (int) Math.ceil(
                        principal / (double) periods
                                + i * (principal - (principal * (m - 1) / (double) periods))
                );
                total += diff;
                System.out.println("Month " + m + ": payment is " + diff);
            }

            System.out.println("Overpayment = " + (total - principal));
            return;
        }

        if ("annuity".equals(type)) {

            if (principal != null && periods != null && payment == null) {

                double pow = Math.pow(1 + i, periods);
                double annuity = principal * (i * pow) / (pow - 1);

                int result = (int) Math.ceil(annuity);

                System.out.println("Your monthly payment = " + result);
                System.out.println("Overpayment = " + (result * periods - principal));
                return;
            }

            if (principal != null && payment != null && periods == null) {
                double n = Math.log(payment / (payment - i * principal)) / Math.log(1 + i);
                int months = (int) Math.ceil(n);

                String formatted = formatMonths(months);

                System.out.println("It will take " + formatted + " to repay this loan!");
                System.out.println("Overpayment = " + (months * payment - principal));
                return;
            }

            if (payment != null && periods != null && principal == null) {
                double credit = payment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
                int result = (int) Math.floor(credit);

                System.out.println("Your loan principal = " + result);
                System.out.println("Overpayment = " + (payment * periods - result));
                return;
            }
        }

        System.out.println("Incorrect parameters");
    }

    private String formatMonths(int totalMonths) {
        int years = totalMonths / 12;
        int months = totalMonths % 12;

        StringBuilder sb = new StringBuilder();

        if (years > 0) {
            sb.append(years).append(" ").append(years == 1 ? "year" : "years");
        }

        if (months > 0) {
            if (years > 0) sb.append(" and ");
            sb.append(months).append(" ").append(months == 1 ? "month" : "months");
        }

        if (years == 0 && months == 0) {
            return "0 months";
        }

        return sb.toString();
    }
}