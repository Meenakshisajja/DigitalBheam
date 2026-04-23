import java.util.Scanner;

public class OnlineExam {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ONLINE EXAM SYSTEM =====");

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        // Login check
        if(user.equals("admin") && pass.equals("1234")) {

            System.out.println("\nLogin Successful!");

            int score = 0;

            // Question 1
            System.out.println("\nQ1: Java is developed by?");
            System.out.println("1. Microsoft");
            System.out.println("2. Sun Microsystems");
            System.out.println("3. Google");
            System.out.println("4. Apple");

            System.out.print("Enter answer: ");
            int ans1 = sc.nextInt();

            if(ans1 == 2) {
                score++;
            }

            // Question 2
            System.out.println("\nQ2: Which keyword is used for inheritance?");
            System.out.println("1. this");
            System.out.println("2. super");
            System.out.println("3. extends");
            System.out.println("4. implements");

            System.out.print("Enter answer: ");
            int ans2 = sc.nextInt();

            if(ans2 == 3) {
                score++;
            }

            // Result
            System.out.println("\n===== RESULT =====");
            System.out.println("Your Score: " + score + "/2");

        } else {
            System.out.println("Invalid Login!");
        }

        sc.close();
    }
}