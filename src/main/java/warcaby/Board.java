package warcaby;

/**
 * Reprezentuje plansze do gry w warcaby.
 */
public class Board {
  Field[][] fields = new Field[8][8]; //macierz 8x8 na pola
  private Color currentTurn; // kolor gracza ktorego jest tura

  /**
   * Konstruktor.
   */
  public Board() {
    initializeFields();
    initializePieces();
    this.currentTurn = Color.WHITE;
  }

  /**
   * Inicjalizuje pola planszy naprzemiennymi kolorami.
   */
  public void initializeFields() {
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
  public void initializePieces() {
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

  //zwracamy pole
  public Field getField(int row, int col) {
    return fields[row][col];
  }

  /**
   * Zwraca kolor obecnego posiadacza tury.
   */
  public Color getCurrentTurn() {
    return currentTurn;
  }

  /**
   * Zmiana posiadacza ruchu (zmiana koloru).
   */
  public void switchTurn() {
    if (this.currentTurn == Color.WHITE) {
      this.currentTurn = Color.BLACK;
    } else {
      this.currentTurn = Color.WHITE;

    }
  }
}


