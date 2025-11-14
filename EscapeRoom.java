import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  public static void main(String[] args) 
  {      
    // describe the game with brief welcome message
    System.out.println("Welcome to the escape room!");
    System.out.println("Get to the other side of the room, and try to avoid walls and traps.");
    System.out.println("Make sure to pick up all the prizes.\n");
    
    // create the GUI game board
    GameGUI game = new GameGUI();
    game.createBoard();
    final int MOVE_SIZE = 60;
    int score = 0;
    Scanner in = new Scanner(System.in);

    String[] validCommands = { 
      "right", "left", "up", "down", "r", "l", "u", "d",
      "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
      "pickup", "p",
      "trap", "t",
      "quit", "q", "end", "e",
      "replay",
      "help", "?"
    };
    boolean play = true;
    while (play)
    {
      System.out.print("Enter command (type 'help' or '?' for options): ");
      String command = in.nextLine().trim().toLowerCase();

      if (command.length() == 0) {
        System.out.println("Invalid command. Type 'help' or '?' for a list of commands.");
        score -= 1;
        System.out.println("Score: " + score);
        continue;
      }

      boolean isValid = false;
      for (String c : validCommands) {
        if (command.equals(c)) {
          isValid = true;
          break;
        }
      }

      if (!isValid) {
        System.out.println("Invalid command. Type 'help' or '?' for a list of commands.");
        score -= 1;
        System.out.println("Score: " + score);
        continue;
      }

      if (command.equals("help") || command.equals("?")) {
        System.out.println("Valid commands:");
        System.out.println("right/r - move right");
        System.out.println("left/l - move left");
        System.out.println("up/u - move up");
        System.out.println("down/d - move down");
        System.out.println("jump/jr - jump right");
        System.out.println("jumpleft/jl - jump left");
        System.out.println("jumpup/ju - jump up");
        System.out.println("jumpdown/jd - jump down");
        System.out.println("pickup/p - pick up a prize");
        System.out.println("trap/t - spring a trap");
        System.out.println("replay - replay the board");
        System.out.println("quit/q, end/e - end the game");
        continue;
      }

      if (command.equals("quit") || command.equals("q") ||
          command.equals("end")  || command.equals("e")) {
        play = false;
        continue;
      }

      int deltaX = 0;
      int deltaY = 0;

      if (command.equals("right") || command.equals("r")) {
        deltaX = MOVE_SIZE;
        deltaY = 0;
        score += game.movePlayer(deltaX, deltaY);
      }
      else if (command.equals("left") || command.equals("l")) {
        deltaX = -MOVE_SIZE;
        deltaY = 0;
        score += game.movePlayer(deltaX, deltaY);
      }
      else if (command.equals("up") || command.equals("u")) {
        deltaX = 0;
        deltaY = -MOVE_SIZE;
        score += game.movePlayer(deltaX, deltaY);
      }
      else if (command.equals("down") || command.equals("d")) {
        deltaX = 0;
        deltaY = MOVE_SIZE;
        score += game.movePlayer(deltaX, deltaY);
      }

      else if (command.equals("jump") || command.equals("jr")) {
        deltaX = MOVE_SIZE;
        deltaY = 0;
        score += game.movePlayer(deltaX, deltaY);
        score += game.movePlayer(deltaX, deltaY);
      }
      else if (command.equals("jumpleft") || command.equals("jl")) {
        deltaX = -MOVE_SIZE;
        deltaY = 0;
        score += game.movePlayer(deltaX, deltaY);
        score += game.movePlayer(deltaX, deltaY);
      }
      else if (command.equals("jumpup") || command.equals("ju")) {
        deltaX = 0;
        deltaY = -MOVE_SIZE;
        score += game.movePlayer(deltaX, deltaY);
        score += game.movePlayer(deltaX, deltaY);
      }
      else if (command.equals("jumpdown") || command.equals("jd")) {
        deltaX = 0;
        deltaY = MOVE_SIZE;
        score += game.movePlayer(deltaX, deltaY);
        score += game.movePlayer(deltaX, deltaY);
      }

      else if (command.equals("pickup") || command.equals("p")) {
        score += game.pickupPrize();
      }

      else if (command.equals("trap") || command.equals("t")) {
        score += game.springTrap(0, 0);
      }

      else if (command.equals("replay")) {
        score += game.replay();
      }

      System.out.println("Score: " + score);
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());

    in.close();
  }
}