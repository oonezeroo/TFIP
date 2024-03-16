import java.util.Random;
import java.util.Scanner;

public class Battleship {
    private static final int BOARD_SIZE = 10;
    private static final int NUM_SHIPS = 5;
    private static final char EMPTY_SPACE = '~';
    private static final char SHIP = 'O';
    private static final char HIT = 'X';
    private static final char MISS = '-';
    
    private char[][] playerBoard;
    private char[][] computerBoard;
    private int playerShipsRemaining;
    private int computerShipsRemaining;
    
    private Random random;
    private Scanner scanner;

    public Battleship() {
        playerBoard = new char[BOARD_SIZE][BOARD_SIZE];
        computerBoard = new char[BOARD_SIZE][BOARD_SIZE];
        random = new Random();
        scanner = new Scanner(System.in);
        initializeBoards();
        playerShipsRemaining = NUM_SHIPS;
        computerShipsRemaining = NUM_SHIPS;
    }

    private void initializeBoards() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                playerBoard[i][j] = EMPTY_SPACE;
                computerBoard[i][j] = EMPTY_SPACE;
            }
        }
    }

    public void printBoards() {
        System.out.println("Your Board:");
        printBoard(playerBoard);
        System.out.println("\nComputer's Board:");
        printBoard(computerBoard);
    }

    private void printBoard(char[][] board) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public void placePlayerShips() {
        System.out.println("Place your battleships:");
        for (int i = 0; i < NUM_SHIPS; i++) {
            placeShip(playerBoard, "Player");
        }
    }

    public void placeComputerShips() {
        for (int i = 0; i < NUM_SHIPS; i++) {
            placeShip(computerBoard, "Computer");
        }
    }

    private void placeShip(char[][] board, String playerName) {
        System.out.println("Placing " + playerName + "'s ship #" + (NUM_SHIPS - (playerName.equals("Player") ? playerShipsRemaining : computerShipsRemaining) + 1));
        int row, col;
        boolean placed;
        do {
            row = random.nextInt(BOARD_SIZE);
            col = random.nextInt(BOARD_SIZE);
            placed = board[row][col] == EMPTY_SPACE;
            if (placed) {
                board[row][col] = SHIP;
            }
        } while (!placed);
    }

    public void play() {
        placePlayerShips();
        placeComputerShips();

        while (!gameOver()) {
            playerTurn();
            if (gameOver()) break;
            computerTurn();
        }

        System.out.println("Game over! " + (playerShipsRemaining == 0 ? "You win!" : "Computer wins!"));
        scanner.close();
    }

    private boolean gameOver() {
        return playerShipsRemaining == 0 || computerShipsRemaining == 0;
    }

    private void playerTurn() {
        int row, col;
        System.out.println("Your turn!");
        do {
            System.out.print("Enter row (0-9): ");
            row = scanner.nextInt();
            System.out.print("Enter column (0-9): ");
            col = scanner.nextInt();
        } while (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE);

        if (computerBoard[row][col] == SHIP) {
            System.out.println("Hit!");
            computerBoard[row][col] = HIT;
            computerShipsRemaining--;
        } else {
            System.out.println("Miss!");
            computerBoard[row][col] = MISS;
        }
    }

    private void computerTurn() {
        int row, col;
        System.out.println("Computer's turn!");
        do {
            row = random.nextInt(BOARD_SIZE);
            col = random.nextInt(BOARD_SIZE);
        } while (playerBoard[row][col] == HIT || playerBoard[row][col] == MISS);

        if (playerBoard[row][col] == SHIP) {
            System.out.println("Your ship has been hit!");
            playerBoard[row][col] = HIT;
            playerShipsRemaining--;
        } else {
            System.out.println("Computer missed!");
            playerBoard[row][col] = MISS;
        }
    }

    public static void main(String[] args) {
        // BattleshipGame game = new BattleshipGame();
        // game.play();
    }

}
