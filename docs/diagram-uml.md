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
        -Color color
        -Piece piece
        +Field(Color color)
        +getPiece() Piece
        +setPiece(Piece piece) void
        +getColor() Color
    }

    class Board {
        -Field[][] fields
        +Board()
        +printBoard() String
        +getField(int row, int col) Field
        +move(Color color, Move move) void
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
        +isGameOver() boolean
        +setGameOver() void
        +hasPieces(Color color) boolean
        +checkGameOver() void
    }

    class MoveValidator {
        +isValidMove(Board, Move, Color) boolean
    }

    class GameController {
        -Game game
        -MoveValidator validator
        +GameController()
        +makeMove(Move, Color) Boolean
        +getGame() Game
    }

    class GameServer {
        -GameController controller
        -ServerSocket serverSocket
        -ClientHandler player1
        -ClientHandler player2
        +start() void
        +handleMove(String text, Color color, ClientHandler sender) void
        +endGame() void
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
    ClientHandler --> GameServer : przekazuje ruchy
```