import java.util.*;

public class CreditCalculator {

    public static void main(String[] args) {
        CreditCalculator calculator = new CreditCalculator();
        calculator.Messages();
    }

    public void Messages() {
        System.out.println("Loan principal: 1000");
        System.out.println("Month 1: repaid 250");
        System.out.println("Month 2: repaid 250");
        System.out.println("Month 3: repaid 500");
        System.out.println("The loan has been repaid!");
    }
}
