package warcaby;

/**
 * Reprezentuje plansze do gry w warcaby.
 */
public class Board {
  private final Field[][] fields = new Field[8][8]; //macierz 8x8 na pola

  /**
   * Konstruktor.
   */
  public Board() {
    initializeFields();
    initializePieces();
  }

  /**
   * Inicjalizuje pola planszy naprzemiennymi kolorami.
   */
  private void initializeFields() {
    for (int i = 0; i < 8; i = i + 1) {
      for (int j = 0; j < 8; j = j + 1) {
        //Jesli suma numeru kolumny i wiersza jest parzysta - pole jest czarne, jesli nie - biale
        if ((i + j) % 2 == 0) {
          fields[i][j] = new Field(Color.BLACK);
        } else {
          fields[i][j] = new Field(Color.WHITE);
        }
      }
    }
  }

  /**
   * Ustawiamy pionki na startowych polach.
   */
  private void initializePieces() {
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 8; j++) {
        if (fields[i][j].getColor() == Color.BLACK) {
          fields[i][j].setPiece(new Piece(Color.BLACK));
        }

        if (fields[7 - i][j].getColor() == Color.BLACK) {
          fields[7 - i][j].setPiece(new Piece(Color.WHITE));
        }
      }
    }
  }

  public String printBoard() 
  {
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < 8; i++) 
    {
      sb.append(i+" ");
        for (int j = 0; j < 8; j++) 
          {
            Field field = fields[i][j];

            if (field.getPiece() == null) 
            {
              sb.append("- ");
            } 

            else if (field.getPiece().getColor() == Color.WHITE) 
            {
              sb.append("W ");
            } 
            
            else 
            {
              sb.append("B ");
            }
        }
        sb.append("\n");
    }
    sb.append("  ");
    for(int i=0; i<8; i++)
    {
      sb.append((char) ('A' + i)+" ");
    }

    return sb.toString();
}

  //zwracamy pole
  public Field getField(int row, int col) {
    return fields[row][col];
  }

  /**
   * Przemieszcza pion na planszy i usuwa zbity pion w przypadku bicia.
   *
   * @param color kolor gracza wykonujacego ruch.
   * @param move  wykonywany ruch.
   */

  public void move(Color color, Move move) {

    // referencja do piece na starym polu
    Piece piece = fields[move.getFromRow()][move.getFromCol()].getPiece();
    

    // Jesli ruch jest biciem (skok o 2 wiersze), usuwamy zbity pion z pola
    if (Math.abs(move.getToRow() - move.getFromRow()) == 2) {
      int midRow = (move.getFromRow() + move.getToRow()) / 2;
      int midCol = (move.getFromCol() + move.getToCol()) / 2;
      fields[midRow][midCol].setPiece(null);
    }

    // przemieszczamy/ustawiamy referencje na nowym polu
    fields[move.getToRow()][move.getToCol()].setPiece(piece);
    // stare pole czyscimy
    fields[move.getFromRow()][move.getFromCol()].setPiece(null);

    System.out.println(printBoard());
  }

}


