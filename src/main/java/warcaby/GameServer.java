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
}
