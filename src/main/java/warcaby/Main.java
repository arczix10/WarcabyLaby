package warcaby;

/**
 * Głowna klasa uruchomieniowa aplikacji.
 */
public class Main {
  /**
   * Głowna metoda uruchomienia aplikacji.
   */
  public static void main(String[] args) {
    Board board = new Board();

    System.out.println("Rozpoczyna: " + board.getCurrentTurn());
    board.switchTurn();
    System.out.println("Następny ruch wykonuje: " + board.getCurrentTurn());
    //
  }
}
