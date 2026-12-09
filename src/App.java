import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("        THE FORGOTTEN SCHOOL");

        System.out.println("\nYou and your 2 friends found an abandoned school.");
        System.out.println("You decided to explore the place.");

        System.out.println("\nDo you want to enter?");
        System.out.println("[1] Yes");
        System.out.println("[2] No");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            classroom();
        } else if (choice == 2) {
            ending1();
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }

    static void classroom() {

        System.out.println("\nYou entered the classroom.");
        System.out.println("Suddenly, you heard a strange noise.");

        System.out.println("\nWhat will you do?");
        System.out.println("[1] Hide under the table");
        System.out.println("[2] Run down the hallway");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            hide();
        } else if (choice == 2) {
            run();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    static void hide() {

        System.out.println("\nYou hid under the table.");
        System.out.println("After a while, everything became quiet.");
        System.out.println("You noticed a small key on the floor.");

        System.out.println("\nWhat will you do?");
        System.out.println("[1] Look for your missing friend");
        System.out.println("[2] Escape by yourself");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            findFriend();
        } else if (choice == 2) {
            ending2();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    static void findFriend() {

        System.out.println("\nYou searched the nearby rooms.");
        System.out.println("Finally, you found your missing friend!");
        System.out.println("Together, you found a locked exit door.");

        System.out.println("\n[1] Use the key and leave together");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            ending4();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    static void run() {

        System.out.println("\nYou ran down the hallway.");
        System.out.println("You noticed a strange figure in the shadows.");

        System.out.println("\nWhat will you do?");
        System.out.println("[1] Hide inside a classroom");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            ending3();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    static void ending1() {

        System.out.println("       ENDING 1: GOOD");

        System.out.println("You decided not to enter the school.");
        System.out.println("You and your friends went home safely.");
    }

    static void ending2() {

        System.out.println("      ENDING 2: SELFISH");
        
        System.out.println("You escaped without looking for your friend.");
        System.out.println("You were safe, but your friend was still missing.");
    }

    static void ending3() {

        System.out.println("        ENDING 3: BAD");

        System.out.println("You entered the classroom to hide.");
        System.out.println("The door closed, and you could not find a way out.");
    }

    static void ending4() {

        System.out.println("       ENDING 4: HAPPY");

        System.out.println("You used the key to unlock the exit.");
        System.out.println("You and your friend escaped safely together.");
    }

}
