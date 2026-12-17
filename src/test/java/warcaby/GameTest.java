package warcaby;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void shouldEndGameWhenWhiteHasNoPieces() {
        // Arrange
        Game game = new Game();

        // Usuwamy wszystkie biale pionki
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = game.getBoard().getField(row, col).getPiece();

                if (piece != null && piece.getColor() == Color.WHITE) {
                    game.getBoard().getField(row, col).setPiece(null);
                }
            }
        }

        // Act
        game.checkPieces();

        // Assert
        assertTrue(game.isGameOver());
    }
}