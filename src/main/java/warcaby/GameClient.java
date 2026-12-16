package warcaby;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class GameClient {
  Socket socket;
  PrintWriter out;
  Scanner in;

  public void connect(String ip, int port) throws IOException {
    socket = new Socket(ip, port);
    // Tworzymy strumienie po polaczeniu z serwerem
    out = new PrintWriter(socket.getOutputStream(), true);
    in = new Scanner(socket.getInputStream());
  }

  public void sendMove(String text) {
    out.println(text);
  }

  public void receiveMessage() {
    // Odpalamy osobny watek do odbierania wiadomosci z serwera,
    // zeby nie blokowac wpisywania ruchow w konsoli
    new Thread(() -> {
      while (in.hasNextLine()) {
        System.out.println(in.nextLine());
      }
    }).start();
  }
}
