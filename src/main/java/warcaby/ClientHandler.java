package warcaby;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientHandler implements Runnable {
  Socket socket;
  Color playerColor;
  GameServer server;
  PrintWriter out;
  Scanner in;

  public ClientHandler(Socket socket, Color playerColor, GameServer server) throws IOException {
    this.socket = socket;
    this.playerColor = playerColor;
    this.server = server;
    this.out = new PrintWriter(socket.getOutputStream(), true);
    this.in = new Scanner(socket.getInputStream());
  }

  public void run() {
    sendMessage("Polaczono! Twoj kolor: " + playerColor);
    // Nasluchujemy w petli na kazdy ruch wpisany przez gracza w konsoli
    while (in.hasNextLine()) {
      String text = in.nextLine();
      server.handleMove(text, playerColor, this);
    }
  }

  public void sendMessage(String message) {
    out.println(message);
  }
}
