package warcaby;

/**
 * Głowna klasa uruchomieniowa aplikacji.
 */
public class Main {
  /**
   * Głowna metoda uruchomienia aplikacji.
   */
  public static void main(String[] args) {
    Game game = new Game();

    System.out.println("Rozpoczyna: " + game.getCurrentTurn());
    board.switchTurn();
    System.out.println("Następny ruch wykonuje: " + game.getCurrentTurn());
    //
  }
}
