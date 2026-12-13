package warcaby;

public class GameController 
{
    //Game game;
    MoveValidator validator;

    public Boolean makeMove()
    {
        return validator.isValidMove();
    }
}
