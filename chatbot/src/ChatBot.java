public class ChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String botName = "AidBot";
        int birthYear = java.time.LocalDate.now().getYear();
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("Hello! My name is " + botName + ".");
        System.out.println("I was created in " + birthYear + ".");

        System.out.println("Please, remind me your name.");
        String yourName = sc.nextLine();
        System.out.println("What a great name you have, " + yourName + "!");

        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
        int rem3 = sc.nextInt();
        int rem5 = sc.nextInt();
        int rem7 = sc.nextInt();
        int age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105;
        System.out.println("Your age is " + age + "; that's a good time to start programming!");

        System.out.println("Now I will prove to you that I can count to any number you want!");
        int num = sc.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.println(i + "!");
        }

        sc.nextLine();
        System.out.println("Let's test your programming knowledge.");
        System.out.println("Why do we use methods?");
        System.out.println("1. To repeat a statement multiple times.");
        System.out.println("2. To decompose a program into several small subroutines.");
        System.out.println("3. To determine the execution time of a program.");
        System.out.println("4. To interrupt the program execution.");

        while (true) {
            int answer = sc.nextInt();
            if (answer == 2) {
                System.out.println("Congratulations, have a nice day!");
                break;
            } else {
                System.out.println("Please, try again.");
            }
        }

        System.out.println("Goodbye, have a nice day!");
        sc.close();
    }
}