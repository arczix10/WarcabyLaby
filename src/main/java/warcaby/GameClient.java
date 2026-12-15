package warcaby;
import java.io.IOException;
import java.net.Socket;

public class GameClient
{
  Socket socket;

  public void connect(String ip, int port) throws IOException
  {
    socket = new Socket(ip, port);
  }

  public void sendMove(Move move) 
  {
//
  }

  public void receiveMessage() 
  {
    //
  }
}
