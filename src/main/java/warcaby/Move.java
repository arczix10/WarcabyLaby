package warcaby;

public class Move 
{
    private final int fromRow;
    private final int fromCol;
    private final int toRow;
    private final int toCol;

    Move(int fromCol, int fromRow, int toCol, int toRow)
    {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
    }

    //Gettery
    public int getFromRow()
    {
        return fromRow;
    }

    public int getFromCol()
    {
        return fromCol;
    }

    public int getToRow()
    {
        return toRow;
    }
    
    public int getToCol()
    {
        return toCol;
    }
}
