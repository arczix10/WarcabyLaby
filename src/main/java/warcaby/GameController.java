package warcaby;

/**
 * Kontroluje przebieg rozgrywki i weryfikuje ruchy graczy.
 */

public class GameController {

  private final Game game;
  private final MoveValidator validator;

  public GameController() {
    this.game = new Game();
    this.validator = new MoveValidator();
  }

  /**
   * Sprawdza i wykonuje ruch gracza na planszy.
   */

  public Boolean makeMove(Move move, Color color) {
    if (color != game.getCurrentTurn()) {
      return false;
    }
    if (validator.isValidMove(game.getBoard(), move, color)) 
    {
      // wykonuje ruch bicie i zmienia ture
      game.getBoard().move(color, move);
      game.switchTurn();

      // Sprawdzamy, czy któryś z graczy stracił wszystkie pionki
        game.checkPieces();
      return true;
    } else {
      return false;
    }
  }

  public Game getGame() {
    return game;
  }
}
