package warcaby;

/*
Tutaj warto zaznaczyc jak wyglada plansza: mamy 8x8 a kazde pole jest postaci ((A-H),(1-8))
Gdzie A-H okrelsaja kolumne, natomiast 1-8 okreslaja wiersz
bialy startuje "na dole" czyli jego piony sa w rzedach 1-3
Zatem kazdy ruch bialego musi byc postaci litera kolejna lub poprzednia w alfabecie, 
liczba zawsze w gore (narazie bez damki)

Kazda komenda ruchu bedzie 4 znakami, 2 pierwsze okreslaja pozycje poczatkowa, 2 kolejne okreslaja pozycje koncowa
Przykladowe ruchy: białego: C1B2 / C1D2, Czarnego: B6A5 / B6C5
*/
public class MoveValidator 
{
    public boolean isValidMove(Board board, Move move, Color color)
    {
    
        if((board.getField(move.getFromRow(), move.getFromCol()) == null)
        && board.getField(move.getFromRow(), move.getFromCol()).getColor() != color)
        {
            //Jezeli na obecnym polu nie ma pionka lub kolor 
            //pionka jest inny niz kolor obecnego gracza
            return false;
        }

        if(color == Color.WHITE)
        {
            return((move.getFromRow() + 1 == move.getToRow()) && 
            (Math.abs(move.getToCol() - move.getFromCol()) == 1) && 
            (move.getToCol() < 8));
        }

        else
        {
            return((move.getFromRow() - 1 == move.getToRow()) && 
            (Math.abs(move.getToCol() - move.getFromCol()) == 1) &&
            (move.getToCol() < 8));   
        }
    }
}
