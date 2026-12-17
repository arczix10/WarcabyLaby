package warcaby;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Reprezentuje klienta gry laczacego sie z serwerem.
 */

public class GameClient {
  boolean isGameRunning = true;
  Socket socket;
  PrintWriter out;
  Scanner in;

  /**
   * Nawiazuje polaczenie z serwerem gry.
   *
   * @param ip   adres IP serwera.
   * @param port numer portu serwera.
   */

  public void connect(String ip, int port) throws IOException {
    socket = new Socket(ip, port);
    // Tworzymy strumienie po polaczeniu z serwerem
    out = new PrintWriter(socket.getOutputStream(), true);
    in = new Scanner(socket.getInputStream());
  }

  public void sendMove(String text) {
    out.println(text);
  }

  /**
   * Uruchamia watek odbierajacy i wyswietlajacy komunikaty z serwera.
   */

  public void receiveMessage() {
    // Odpalamy osobny watek do odbierania wiadomosci z serwera,
    // zeby nie blokowac wpisywania ruchow w konsoli
    new Thread(() -> {
      while (in.hasNextLine() && isGameRunning) {
        String message = in.nextLine();
        if (message.equals("GAME_OVER")) 
        {
          System.exit(0);
        }

        if (message.equals("ROOM_FULL")) 
        {
          System.out.println("Niestety, gra jest juz pelna! Sprobuj dolaczyc pozniej.");
          isGameRunning = false;
          try 
          {
              socket.close();
              System.exit(0);
          } 
          catch (IOException e) 
          {
              e.printStackTrace();
          }

          return;
        }
        System.out.println(message);
      }
    }).start();
  }

  public boolean isGameRunning() {
    return isGameRunning;
  }
}
