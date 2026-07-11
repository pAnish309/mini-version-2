import java.util.*;

public class Game {

    static Scanner sc = new Scanner(System.in);

    static int lives = 3;
    static int score = 0;
    static int room = 1;

    static boolean flashlight = false;
    static boolean key = false;
    static boolean usb = false;

    static String playerName;

    // ===============================
    // Main Method
    // ===============================
    public static void main(String[] args) throws Exception {

        intro();

        while (true) {

            menu();

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input!");
                continue;
            }

            switch (choice) {

                case 1:
                    startGame();
                    break;

                case 2:
                    rules();
                    break;

                case 3:
                    leaderboard();
                    break;

                case 4:
                    System.out.println("Mission Aborted...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

    // ===============================
    static void intro() throws Exception {

        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║              ESCAPEX v3.0                 ║");
        System.out.println("║          AI CYBER ESCAPE ROOM             ║");
        System.out.println("╚════════════════════════════════════════════╝");

        System.out.print("\nEnter Agent Name : ");
        playerName = sc.nextLine();

        System.out.print("\nConnecting");

        try {
            for (int i = 0; i < 8; i++) {
                System.out.print(".");
            }
            // Sleep once instead of sleeping inside the loop
            Thread.sleep(8 * 300);

            System.out.println("\n");
            System.out.println("ACCESS GRANTED");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }

    // ===============================
    static void menu() {

        System.out.println("\n==============================");
        System.out.println("1. Start Mission");
        System.out.println("2. Rules");
        System.out.println("3. Leaderboard");
        System.out.println("4. Exit");
        System.out.println("==============================");

        System.out.print("Choose : ");

    }

    // ===============================
    static void rules() {

        System.out.println("\n========== GAME RULES ==========");

        System.out.println("1. You have 3 Lives.");
        System.out.println("2. Solve all 4 Rooms.");
        System.out.println("3. Wrong Answer = Lose 1 Life.");
        System.out.println("4. Collect Items.");
        System.out.println("5. Defeat AI Boss.");

        System.out.println("==============================");

    }

    // ===============================
    static void startGame() throws Exception {

        loading();

        room1();

    }

    // ===============================
    static void loading() throws Exception {

        System.out.println();

        System.out.print("Loading Mission ");

        int steps = 20;
        for (int i = 0; i <= steps; i++) {
            System.out.print("█");
        }
        Thread.sleep(120L * (steps + 1));

        System.out.println(" 100%");
        Thread.sleep(1000);

    }

    // ===============================
    static void status() {

        System.out.println();
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║ Agent : " + playerName);

        System.out.println("║ Lives : " + lives);
        System.out.println("║ Score : " + score);
        System.out.println("║ Room  : " + room);

        System.out.print("║ Inventory : ");

        if (flashlight)
            System.out.print("[Flashlight] ");

        if (key)
            System.out.print("[Key] ");

        if (usb)
            System.out.print("[USB] ");

        System.out.println();

        System.out.println("╚════════════════════════════════════════════╝");

    }

    // ===============================
    static void room1() throws Exception {

        status();

        System.out.println("\nROOM 1");
        System.out.println("-------------------------");

        System.out.println("The Security Door is Locked.");

        System.out.println();
        System.out.println("1.Open Drawer");
        System.out.println("2.Check Computer");
        System.out.println("3.Look Under Table");

        System.out.print("\nChoose : ");

        int ch = Integer.parseInt(sc.nextLine());

        if (ch == 1) {

            System.out.println();

            System.out.println("You found a Flashlight.");

            flashlight = true;

            score += 50;

            System.out.println();

            System.out.println("Solve Password");

            System.out.println();

            System.out.println("I have keys but no locks.");
            System.out.println("I have space but no room.");

            System.out.print("\nAnswer : ");

            String ans = sc.nextLine();

            if (ans.equalsIgnoreCase("keyboard")) {

                System.out.println("\nACCESS GRANTED");

                score += 100;

                room++;

                room2();

            } else {

                lives--;

                gameOverCheck();

            }

        } else {

            System.out.println("\nWrong Choice");

            lives--;

            gameOverCheck();

        }

    }

    // ===============================
static void room2() throws Exception {

    status();

    System.out.println("\nROOM 2 - SERVER ROOM");
    System.out.println("-------------------------");

    System.out.println("The room is dark.");
    System.out.println("Only your Flashlight can help.");

    if (!flashlight) {
        System.out.println("You need a Flashlight!");
        lives--;
        gameOverCheck();
        return;
    }

    System.out.println("\nYou discover a locked server.");

    System.out.println("\nQuestion:");
    System.out.println("What is the binary value of decimal number 10?");

    System.out.print("\nAnswer : ");

    String ans = sc.nextLine();

    if (ans.equals("1010")) {

        System.out.println("\nCorrect!");
        System.out.println("You found a KEY.");

        key = true;
        score += 150;
        room++;

        room3();

    } else {

        System.out.println("\nWrong Answer!");

        lives--;

        gameOverCheck();
    }
}

    // ===============================
static void room3() throws Exception {

    status();

    System.out.println("\nROOM 3 - AI LAB");
    System.out.println("-------------------------");

    if (!key) {

        System.out.println("The laboratory door is locked.");
        System.out.println("You need the KEY.");

        lives--;

        gameOverCheck();
        return;

    }

    System.out.println("You unlocked the laboratory.");

    System.out.println("\nProgramming Puzzle");

    System.out.println("Which keyword is used to create an object in Java?");
    System.out.println("A. class");
    System.out.println("B. new");
    System.out.println("C. public");
    System.out.println("D. static");

    System.out.print("\nAnswer : ");

    String ans = sc.nextLine();

    if (ans.equalsIgnoreCase("B") || ans.equalsIgnoreCase("new")) {

        System.out.println("\nCorrect!");

        System.out.println("You obtained the USB Weapon.");

        usb = true;

        score += 200;

        room++;

        room4();

    } else {

        System.out.println("\nWrong Answer!");

        lives--;

        gameOverCheck();

    }
}

   // ===============================
static void room4() throws Exception {

    status();

    System.out.println("\nROOM 4 - AI CORE");
    System.out.println("-------------------------");

    System.out.println("Before facing the AI Boss,");
    System.out.println("you must disable the Firewall.");

    System.out.println("\nQuestion:");
    System.out.println("What does CPU stand for?");

    System.out.print("\nAnswer : ");

    String ans = sc.nextLine();

    if (ans.equalsIgnoreCase("Central Processing Unit")) {

        System.out.println("\nFirewall Disabled!");

        score += 250;

        bossFight();

    } else {

        System.out.println("\nFirewall Rejected!");

        lives--;

        gameOverCheck();

    }

}
    static void bossFight() throws Exception {
        status();

        System.out.println("\nBOSS FIGHT - AI OVERLORD");
        System.out.println("-------------------------");

        System.out.println("The final AI awaits...");
        System.out.println("1. Attack with USB");
        System.out.println("2. Negotiate");
        System.out.print("\nChoose : ");

        int ch = Integer.parseInt(sc.nextLine());

        if (ch == 1) {
            if (usb) {
                System.out.println("\nBOSS DEFEATED!");
                score += 500;
                System.out.println("\nMISSION COMPLETE");
                System.exit(0);
            } else {
                System.out.println("\nYou need the USB to defeat the boss!");
                lives--;
                gameOverCheck();
            }
        } else {
            System.out.println("\nBoss overloads your system!");
            lives = 0;
            gameOverCheck();
        }
    }

    static void leaderboard() {
        System.out.println("\nNo Scores Yet.");
    }

    static void gameOverCheck() throws Exception {

        if (lives <= 0) {

            System.out.println("\nMISSION FAILED");
            System.exit(0);

        } else {

            System.out.println("\nLives Left : " + lives);

            // Return to the current room instead of always room1
            switch (room) {
                case 1 -> room1();
                case 2 -> room2();
                case 3 -> room3();
                case 4 -> room4();
                default -> room1();
            }

        }

    }
}