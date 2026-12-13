package Warcaby;

public class Field 
{
    private final Color color;
    private Piece piece = null;

    public Field(Color color)
    {
        this.color = color;
    }

    public Piece getPiece()
    {
        return piece;
    }

    public void setPiece(Piece piece)
    {
        this.piece = piece;
    }
    
    public boolean isEmpty()
    {
        return this.piece == null;
    }

    //funkcja pomocnicza w przyszlosci do GUI
    public Color getColor()
    {
        return color;
    }
}
