package warcaby;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

public class GameServer 
{
  private GameController controller;
  private ServerSocket serverSocket;
  private ClientHandler player1;
  private ClientHandler player2;
  private boolean gameRunning = false;
    public void start() throws IOException 
    {
        serverSocket = new ServerSocket(5000);
        controller = new GameController();
        System.out.println("Czekamy na graczy...");
        Socket player1 = serverSocket.accept();
        System.out.println("Polaczylem pierwszego gracza");
        Socket player2 = serverSocket.accept();
        System.out.println("Both players connected!");
        gameRunning = true;
        this.run();
    }

    private void run()
    {
      while(gameRunning)
      {
        if(controller.getGame().isGameOver())
        {
          gameRunning = false;
        }
      }
    }
  public void handleMove(String text, Color color, ClientHandler sender) {
    // Usuwamy myslnik i zmienamy na duza litere, np. z "a1-b1" robi "A1B1"
    text = text.toUpperCase().replace("-", "");
    if (text.length() != 4) {
      sender.sendMessage("Zly format, Wpisz np. A3-B4");
      return;
    }

    int fromCol = text.charAt(0) - 'A';
    int fromRow = Character.getNumericValue(text.charAt(1));
    int toCol = text.charAt(2) - 'A';
    int toRow = Character.getNumericValue(text.charAt(3));

    Move move = new Move(fromCol, fromRow, toCol, toRow);

    if (controller.makeMove(move, color)) {
      player1.sendMessage("Gracz " + color + " ruszyl sie: " + text);
      player2.sendMessage("Gracz " + color + " ruszyl sie: " + text);
    } else {
      sender.sendMessage("Nie mozesz wykonac takiego ruchu!");
    }
  }

}
