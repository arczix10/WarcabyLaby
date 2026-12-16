package warcaby;

/**
 * Zarzadza przebiegiem rozgrywki i turami graczy.
 */
public class Game {
  private final Board board;
  private Color currentTurn;
  private volatile boolean gameOver = false;

  /**
   * Tworzy nowa gre, inicjalizuje plansze i ustawia pierwsza ture dla bialych.
   */
  public Game() 
  {
    this.board = new Board();
    this.currentTurn = Color.WHITE;
    this.gameOver = false;
  }

  /**
   * Zwraca obiekt aktualnej planszy.
   */
  public Board getBoard() {
    return board;
  }

  /**
   * Zwraca kolor gracza, ktorego aktualnie jest tura.
   */
  public Color getCurrentTurn() {
    return currentTurn;
  }

  /**
   * Przelacza ture na kolejnego gracza.
   */
  public void switchTurn() {
    if (this.currentTurn == Color.WHITE) {
      this.currentTurn = Color.BLACK;
    } else {
      this.currentTurn = Color.WHITE;
    }
  }

  public boolean isGameOver() 
  {
    return gameOver;
  }

  public void setGameOver()
  {
    gameOver = true;
  }
}
