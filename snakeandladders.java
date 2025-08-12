import java.util.*;

public class SnakeLadder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int playerPosition = 0;

        Map<Integer, Integer> snakes = new HashMap<>();
        snakes.put(16, 6);
        snakes.put(48, 30);
        snakes.put(64, 60);
        snakes.put(79, 19);
        snakes.put(93, 68);
        snakes.put(95, 24);
        snakes.put(97, 76);
        snakes.put(98, 78);

        Map<Integer, Integer> ladders = new HashMap<>();
        ladders.put(1, 38);
        ladders.put(4, 14);
        ladders.put(9, 31);
        ladders.put(21, 42);
        ladders.put(28, 84);
        ladders.put(36, 44);
        ladders.put(51, 67);
        ladders.put(71, 91);
        ladders.put(80, 100);

        Random random = new Random();

        while (playerPosition < 100) {
            System.out.print("Press Enter to roll the dice: ");
            scanner.nextLine();

            int diceRoll = random.nextInt(6) + 1;
            System.out.println("You rolled: " + diceRoll);

            if (playerPosition + diceRoll <= 100) {
                playerPosition += diceRoll;
            }

            if (snakes.containsKey(playerPosition)) {
                System.out.println("Oops! Snake bite!");
                playerPosition = snakes.get(playerPosition);
            } else if (ladders.containsKey(playerPosition)) {
                System.out.println("Yay! Ladder climb!");
                playerPosition = ladders.get(playerPosition);
            }

            System.out.println("Current position: " + playerPosition);
        }

        System.out.println("Congratulations! You won the game!");
    }
}
