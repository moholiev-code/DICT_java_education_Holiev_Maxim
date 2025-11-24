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
    }
}