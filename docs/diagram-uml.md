```mermaid
classDiagram
    class Color {
        <<enumeration>>
        WHITE
        BLACK
    }

    class Piece {
        -Color color
        +Piece(Color color)
        +getColor() Color
    }

    class Field {
        -int row
        -int column
        -Piece piece
        +Field(int row, int column)
        +getPiece() Piece
        +setPiece(Piece piece) void
        +isEmpty() boolean
    }

    class Board {
        -Field[][] fields
        +Board()
        +getField(int row, int col) Field
        -initializeFields() void
        -initializePieces() void
    }

    class Move {
        -int fromRow
        -int fromCol
        -int toRow
        -int toCol
        +Move(int, int, int, int)
    }

    class Game {
        -Board board
        -Color currentTurn
        -boolean gameOver
        +Game()
        +getBoard() Board
        +getCurrentTurn() Color
        +switchTurn() void
    }

    class MoveValidator {
        +isValidMove(Board, Move, Color) boolean
    }

    class GameController {
        -Game game
        -MoveValidator validator
        +makeMove(Move, Color) boolean
    }

    class GameServer {
        -GameController controller
        +start() void
    }

    class ClientHandler {
        -Socket socket
        -Color playerColor
        +run() void
        +sendMessage(String) void
    }

    class GameClient {
        -Socket socket
        +connect(String ip, int port) void
        +sendMove(Move) void
        +receiveMessages() void
    }

    Board "1" -- "64" Field : zawiera
    Field "1" o-- "0..1" Piece : przechowuje
    Piece --> Color : posiada kolor
    Game "1"-- "1" Board : zarządza
    Game --> Color : aktualna tura
    GameController --> Game : zarządza
    GameController --> MoveValidator : sprawdza ruchy
    GameController ..> Move : wykorzystuje
    GameServer --> GameController : przekazuje ruchy
    GameServer "1" o-- "2" ClientHandler : obsługuje
    GameClient ..> Move : wysyła
```