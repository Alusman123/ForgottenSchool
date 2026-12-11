import java.util.Scanner;

// ENCAPSULATION
class Player {
    private String name;
    private int fear = 0;
    public Player(String name) { this.name = name; }
    public String getName() { return name; }
    public int getFear() { return fear; }
    public void addFear(int amount) { fear += amount; }
}

// ABSTRACTION
abstract class Ending {
    abstract void showEnding();
}

// INHERITANCE AND POLYMORPHISM
class GoodEnding extends Ending {
    @Override void showEnding() {
        System.out.println("\n========== ENDING 1: THE ONE WHO STAYED ==========");
        System.out.println("You decided not to run away.");
        System.out.println("While your friends hesitated at the school gate, you went back inside.");
        System.out.println("You found them trapped in the old classroom, too scared to move.");
        System.out.println("You held their hands and led them out, one by one.");
        System.out.println("The school bell rang for the last time, and then everything went silent.");
        System.out.println("You all walked home together, alive, and no one was left behind.");
        System.out.println("You were scared too, but you chose to be brave for your friends.");
        System.out.println("=====================================================");
    }
}

class SelfishEnding extends Ending {
    @Override void showEnding() {
        System.out.println("\n ENDING 2: A SELFISH ESCAPE");
        System.out.println("You escaped without looking for your friends.");
        System.out.println("You were safe, but your friends are still missing.");
    }
}

class BadEnding extends Ending {
    @Override void showEnding() {
        System.out.println("\n ENDING 3: BAD LUCK");
        System.out.println("You entered the classroom to hide.");
        System.out.println("The door closed, and you could not find a way out.");
        System.out.println("Your fear reached 100. You panicked and froze.");
    }
}

class HappyEnding extends Ending {
    @Override void showEnding() {
        System.out.println("\n ENDING 4: NO ONE LEFT BEHIND");
        System.out.println("You used the key to unlock the exit.");
        System.out.println("You and your friends escaped safely together.");
    }
}

// MAIN CLASS
public class Main {
    static Scanner sc = new Scanner(System.in);
    static Player player;

    static int getValidChoice(int min, int max) {
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            } else {
                int choice = sc.nextInt();
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Invalid choice! Please enter a number between " + min + " and " + max + ".");
            }
            System.out.print("Enter your choice: ");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println(" THE FORGOTTEN SCHOOL");
            System.out.print("\nEnter your name: ");
            String name = sc.nextLine();
            if (name.isEmpty()) name = sc.nextLine();
            player = new Player(name);

            System.out.println("\nWelcome, " + player.getName() + "!");
            System.out.println("You and your 2 friends found an abandoned school.");
            System.out.println("You decided to explore the place.");
            System.out.println("\nDo you want to enter?");
            System.out.println("[1] Yes");
            System.out.println("[2] No");
            System.out.print("Enter your choice: ");
            int choice = getValidChoice(1, 2);
            if (choice == 1) {
                classroom();
            } else if (choice == 2) {
                ending1();
            } else {
                System.out.println("Invalid choice.");
            }

            System.out.println("\nDo you want to play again?");
            System.out.println("[1] Yes, play again");
            System.out.println("[2] No, exit");
            System.out.print("Enter your choice: ");
            int again = getValidChoice(1, 2);
            if (again == 2) {
                System.out.println("\nThanks for playing, " + player.getName() + "!");
                break;
            }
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
        int choice = getValidChoice(1, 2);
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
        System.out.println("[1] Look for your missing friends");
        System.out.println("[2] Escape by yourself");
        System.out.print("Enter your choice: ");
        int choice = getValidChoice(1, 2);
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
        System.out.println("Finally, you found your missing friends!");
        System.out.println("Together, you found a locked exit door.");
        System.out.println("\n[1] Use the key and leave together");
        System.out.print("Enter your choice: ");
        int choice = getValidChoice(1, 1);
        if (choice == 1) {
            ending4();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    // * DITO LANG YUNG BAGONG FEAR METER *
    static void run() {
        System.out.println("\nYou ran down the hallway.");
        player.addFear(50);
        System.out.println("Fear: " + player.getFear() + "/100");
        System.out.println("You noticed a strange figure in the shadows.");
        System.out.println("\nWhat will you do?");
        System.out.println("[1] Hide inside a classroom");
        System.out.print("Enter your choice: ");
        int choice = getValidChoice(1, 1);
        if (choice == 1) {
            player.addFear(50);
            System.out.println("Fear: " + player.getFear() + "/100");
            ending3();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    // POLYMORPHISM
    static void displayEnding(Ending ending) {
        ending.showEnding();
    }

    static void ending1() {
        displayEnding(new GoodEnding());
        showCredits();
    }

    static void ending2() {
        displayEnding(new SelfishEnding());
        showCredits();
    }

    static void ending3() {
        displayEnding(new BadEnding());
        showCredits();
    }

    static void ending4() {
        displayEnding(new HappyEnding());
        showCredits();
    }
    static void showCredits() {
        System.out.println("\n==========CREDITS==========");
        System.out.println("Game: The Forgotten School");
        System.out.println("Developed by:");
        System.out.println("1. Bombay, Ejhay Joshua C.");
        System.out.println("2. Odo, Chelcy Anne S.");
        System.out.println("3. Gabriel, Alia B.");
        System.out.println("Thank you for playing! The Forgotten School");
        System.out.println("===========================");
        }
    }
