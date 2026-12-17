package warcaby;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testy jednostkowe sprawdzajace plansze, walidacje ruchow
 * oraz przebieg tury w GameController.
 */
public class WarcabyTest {


  @Test
  public void testValidMove() {
    Board board = new Board();
    MoveValidator validator = new MoveValidator();

    // Poprawny ruch bialego B5 (col 1, row 5) > A4 (col 0, row 4)
    Move validWhiteMove = new Move(1, 5, 0, 4);
    assertTrue(validator.isValidMove(board, validWhiteMove, Color.WHITE));

    // Niepoprawny ruch bialego do tylu B5 > A6 pole zajete i zly kierunek
    Move backwardMove = new Move(1, 5, 0, 6);
    assertFalse(validator.isValidMove(board, backwardMove, Color.WHITE));

    // Proba ruszenia pustego pola: A4 > B3
    Move emptyFieldMove = new Move(0, 4, 1, 3);
    assertFalse(validator.isValidMove(board, emptyFieldMove, Color.WHITE));
  }


  @Test
  public void TestTurnSwitch() {
    GameController controller = new GameController();

    // Na start jest tura bialych - czarny nie moze sie ruszyc
    Move blackFirst = new Move(0, 2, 1, 3);
    assertFalse(controller.makeMove(blackFirst, Color.BLACK));

    // Bialy wykonuje poprawny ruch B5 > A4
    Move whiteMove = new Move(1, 5, 0, 4);
    assertTrue(controller.makeMove(whiteMove, Color.WHITE));

    // Po ruchu tura powinna przejsc na czarnych
    assertEquals(Color.BLACK, controller.getGame().getCurrentTurn());

    // Bialy nie moze wykonac drugiego ruchu z rzedu
    Move whiteSecond = new Move(3, 5, 2, 4);
    assertFalse(controller.makeMove(whiteSecond, Color.WHITE));
  }

  @Test
  public void testGameOver() {
    GameController controller = new GameController();
    Board board = controller.getGame().getBoard();

    // Usuwamy wszystkie czarne pionki z planszy
    for (int row = 0; row < 8; row++) {
      for (int col = 0; col < 8; col++) {
        Piece p = board.getField(row, col).getPiece();
        if (p != null && p.getColor() == Color.BLACK) {
          board.getField(row, col).setPiece(null);
        }
      }
    }

    controller.getGame().checkPieces();
    assertTrue(controller.getGame().isGameOver());
  }
}
