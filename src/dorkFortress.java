import java.util.Scanner;
import java.util.Random;

public class dorkFortress {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    //Positions
    static int dorkRow = -1;
    static int dorkCol = -1;
    static int trogdorRow = -1;
    static int trogdorCol = -1;
    static int SIZE;
    static String[][] fortress;
    static boolean gameOver = false;
    //Visuals/Emojis
    static final String WALL = "🧱";
    static final String PATH = "⬛️";
    static final String DORK = "🤓";
    static final String TROGDOR = "🐉";
    static final String EXIT = "🚪";


    static final String Title = "╔══════════════════════════════\n" +
            "║     W E L COME TO  D O R K FORTRESS!       ║\n" +
            "║      ║\n" +
            "╚═════════════════════════════════";


    public static void main(String[] args) {
        SIZE = displayIntroGetSIZE();
        generateFortressGrid();
        placeObjects();
        beginGamePlay();


        scanner.close();


    }

    static int displayIntroGetSIZE() {
        System.out.println(Title);
        System.out.println("\nWelcome, adventurer!");
        System.out.println("You are the Dork " + DORK + " trapped in a fortress.");
        System.out.println("Find the exit " + EXIT + " before Trogdor " + TROGDOR + " catches you!");
        System.out.println("\nCONTROLS:");
        System.out.println(" Move up : W");
        System.out.println(" Move down : S");
        System.out.println(" Move left : A");
        System.out.println(" Move Right : D");
        System.out.println("\nAvoid walls " + WALL + " and don't let Trogdor catch you!");
        System.out.print("\nPlease enter an integer to choose your fortress size (recommended 11): ");
        int size = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return size;
    }

    static void generateFortressGrid() {
        fortress = new String[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) {
                    fortress[i][j] = WALL;

                } else {
                if (random.nextInt(100) < 25) {
                    fortress[i][j] = WALL;
                } else {
                    fortress[i][j] = PATH;
                }
            }
        }
    }
}
static void placeExit()  {
        while (true) {
            int row = random.nextInt(SIZE -2) + 1;
            int col = random.nextInt(SIZE -2) +1;

            if (fortress[row][col].equals(PATH)) {
                fortress[row][col] = EXIT;
                break;
            }
        }
    }
    static void dorkPlacement() {
        while (true) {
            int row = random.nextInt(SIZE -2) + 1;
            int col = random.nextInt(SIZE -2) +1;

            if (fortress[row][col].equals(PATH)) {
                dorkRow = row;
                dorkCol = col;
                break;
            }
        }
    }

        static void placeTrogdor() {
            while (true) {
            int row = random.nextInt(SIZE -2) +1;
            int col = random.nextInt(SIZE -2) + 1;

            if (fortress[row][col].equals(PATH) && !(row == dorkRow && col == dorkCol)) {
            trogdorRow = row;
             trogdorCol = col;
             break;
            }
        }
    }

    static void printFortressGrid() {
        System.out.println("\n" + "=".repeat(SIZE *3));
        for (int i = 0; i < SIZE; i ++) {
            for (int j = 0; j <SIZE; j++) {
                if (i == dorkRow && j == dorkCol) {
                    System.out.println(DORK);
                }
                else if (i == trogdorRow && j == trogdorCol) {
                    System.out.println(TROGDOR);

                }
                else {
                    System.out.println(fortress[i][j]);
                }
            }
            System.out.println();
        }
        System.out.println("=.".repeat(SIZE *3));
    }

    static void placeObjects() {
        placeExit();
        dorkPlacement();
        placeTrogdor();
    }

    static void moveDork() {
        System.out.print("Your move (W/A/S/D): ");
        String move = scanner.nextLine().toUpperCase();


        int newRow = dorkRow;
        int newCol = dorkCol;


        switch (move) {
            case "W":
                newRow = dorkRow - 1;
                break;
            case "A":
                newCol = dorkCol -1;
                break;
            case "S" :
                newRow = dorkRow + 1;
                break;
            case "D":
                newCol = dorkCol + 1;
                break;

            default:
                System.out.println("Error invalid input! Use W,A,S, or D Only!");
                moveDork();
                return;
        }

        String targetCell = fortress[newRow][newCol];

        if (targetCell.equals(WALL)) {
            System.out.println("You can't pass through walls! Try again!");
            moveDork();
        } else if (targetCell.equals(EXIT)) {
            dorkRow = newRow;
            dorkCol = newCol;
            printFortressGrid();
            System.out.println("You reached the exit of the fortress! You win! 🎖️🎉");
            gameOver = true;
        } else if (targetCell.equals(PATH)) {

            dorkRow = newRow;
            dorkCol = newCol;
        }
    }

    static void moveTrogdor() {
        while (true) {
            int direction = random.nextInt(4);
            int newRow = trogdorRow;
            int newCol = trogdorCol;

            switch (direction) {
                case 0:
                    newRow = trogdorRow -1;
                    break;
                case 1:
                    newCol = trogdorCol -1;
                    break;

                case 2:
                    newRow = trogdorRow +1;
                    break;
                case 3:
                    newCol = trogdorCol +1;
                    break;
            }


            String targetCell = fortress[newRow][newCol];

            if (targetCell.equals(PATH) || targetCell.equals(EXIT)) {
                trogdorRow = newRow;
                trogdorCol = newCol;

                if (trogdorRow == dorkRow && trogdorCol == dorkCol) {
                    printFortressGrid();
                    System.out.println(" 🔥Trogdor caught you and is on his way to burninate your village!🐉");
                    gameOver = true;
                    System.out.println("Game Over! ☠️");
                }
                break;
            }
        }
    }


    static void  beginGamePlay() {
        while (!gameOver) {
            printFortressGrid();
            moveDork();
            if (! gameOver) {
                moveTrogdor();
            }
        }
    }
}
