package warcaby;

public class GameController 
{

  private Game game;
  private MoveValidator validator;

  public GameController() 
  {
    this.game = new Game();
    this.validator = new MoveValidator();
  }

  public Boolean makeMove(Move move, Color color) 
  {
    if (color != game.getCurrentTurn()) 
    {
      return false;
    }
      if (validator.isValidMove(game.getBoard(), move, color)) 
    {
      // wykonuje ruch bicie i zmienia ture
      game.getBoard().move(color, move);
      game.switchTurn();
      return true;
    }

    else 
    {
      return false;
    }
  }

  public Game getGame()
  {
    return game;
  }
}
