package warcaby;

/**
 * Kontroluje przebieg rozgrywki i weryfikuje ruchy graczy.
 */

public class GameController {

  private Game game;
  private MoveValidator validator;

  public GameController() {
    this.game = new Game();
    this.validator = new MoveValidator();
  }

  /**
   * Sprawdza i wykonuje ruch gracza na planszy.
   */

  public Boolean makeMove(Move move, Color color) {
    if (color != game.getCurrentTurn()) {
      System.out.println("zly kolor");
      return false;
    }
    if (validator.isValidMove(game.getBoard(), move, color)) {
      // wykonuje ruch bicie i zmienia ture
      game.getBoard().move(color, move);
      game.switchTurn();
      return true;
    } else {
      System.out.println("zly ruch");
      return false;
    }
  }

  public Game getGame() {
    return game;
  }
}
