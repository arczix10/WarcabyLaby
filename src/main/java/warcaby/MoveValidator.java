package warcaby;

/*
Tutaj warto zaznaczyc jak wyglada plansza: mamy 8x8 a kazde pole jest postaci ((A-H),(0-7))
Gdzie A-H okrelsaja kolumne, natomiast 0-7 okreslaja wiersz
bialy startuje "na gorze" czyli jego piony sa w rzedach 5-7
Zatem kazdy ruch bialego musi byc postaci litera kolejna lub poprzednia w alfabecie, 
liczba zawsze w dol (narazie bez damki)
*/

/**
 * Kazda komenda ruchu bedzie 4 znakami,
 * 2 pierwsze okreslaja pozycje poczatkowa, 2 kolejne okreslaja pozycje koncowa.
 * Przykladowe ruchy: białego: B5A4 / B5C4, Czarnego: C1B2 / C1D2,
 */
public class MoveValidator {
  /**
   * Sprawdza, czy ruch lub bicie jest zgodne z zasadami gry.
   *
   * @return true jesli ruch jest poprawny, false w przeciwnym razie.
   */

  public boolean isValidMove(Board board, Move move, Color color) {

    Piece piece = board.getField(move.getFromRow(), move.getFromCol()).getPiece();


    int fromRow = move.getFromRow();
    int fromCol = move.getFromCol();
    int toRow = move.getToRow();
    int toCol = move.getToCol();

    // Sprawdzamy granice planszy
    if (fromRow < 0 || fromRow >= 8 ||
        fromCol < 0 || fromCol >= 8 ||
        toRow < 0 || toRow >= 8 ||
        toCol < 0 || toCol >= 8) 
    {
      return false;
    }

    if (piece == null || piece.getColor() != color) 
    {
      return false;
    }

    // Pole docelowe
    Piece targetPiece = board.getField(toRow, toCol).getPiece();

    /*
     * Bicie pojedyncze,przeskok o 2 pola po przekatnej
     * do przodu lub do tylu. Sprawdzamy czy po srodku stoi pion przeciwnika
     * i czy pole docelowe za nim jest puste.
     */
    if (Math.abs(toRow - fromRow) == 2 && Math.abs(toCol - fromCol) == 2) 
      {
      int midRow = (fromRow + toRow) / 2;
      int midCol = (fromCol + toCol) / 2;
      Piece midPiece = board.getField(midRow, midCol).getPiece();

      return (midPiece != null
              && midPiece.getColor() != color
              && board.getField(move.getToRow(), move.getToCol()).getPiece() == null)
              && targetPiece == null;
      }


     // Zwykły ruch - pole docelowe musi być puste
    if (targetPiece != null) {
      return false;
    }

    // Kierunek ruchu
    if (color == Color.WHITE) {
      return fromRow - 1 == toRow
          && Math.abs(toCol - fromCol) == 1;
    } 
    else 
    {
      return fromRow + 1 == toRow
          && Math.abs(toCol - fromCol) == 1;
    }
  }
}
