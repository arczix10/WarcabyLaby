package warcaby;

public class GameController 
{
    Game game;
    MoveValidator validator;

    public Boolean makeMove(Move move, Color color)
    {
            if(validator.isValidMove(game.getBoard(), move, color))
            {
                return true;
            }
            else
            {
                return false;
            }
    }
}
