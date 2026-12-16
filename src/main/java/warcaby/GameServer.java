package warcaby;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

public class GameServer {
  private GameController controller;
  private ServerSocket serverSocket;
  private ClientHandler player1;
  private ClientHandler player2;
  private boolean gameRunning = false;

  public void start() throws IOException {
    serverSocket = new ServerSocket(5000);
    controller = new GameController();
    System.out.println("Czekamy na graczy...");
    Socket socket1 = serverSocket.accept();
    System.out.println("Polaczylem pierwszego gracza");
    Socket socket2 = serverSocket.accept();
    System.out.println("Both players connected!");

    // Przypisujemy graczy do handlerow, przydzielamy kolory i odpalamy osobne watki
    // zeby serwer mogl nasluchiwac obu graczy jednoczesnie
    player1 = new ClientHandler(socket1, Color.WHITE, this);
    player2 = new ClientHandler(socket2, Color.BLACK, this);

    new Thread(player1).start();
    new Thread(player2).start();

    gameRunning = true;
    this.run();

  }

  private void run() {
    while (gameRunning) {
      if (controller.getGame().isGameOver()) {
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
    // Zamieniamy litery kolumn na indeksy 0-7 (odejmujac 'A') oraz znaki wierszy na cyfry
    int fromCol = text.charAt(0) - 'A';
    int fromRow = Character.getNumericValue(text.charAt(1));
    int toCol = text.charAt(2) - 'A';
    int toRow = Character.getNumericValue(text.charAt(3));

    Move move = new Move(fromCol, fromRow, toCol, toRow);
    // Sprawdzamy ruch na serwerze - jesli jest git, wysylamy info do obu graczy
    if (controller.makeMove(move, color)) {
      player1.sendMessage("Gracz " + color + " ruszyl sie: " + text);
      player2.sendMessage("Gracz " + color + " ruszyl sie: " + text);
    } else {
      sender.sendMessage("Nie mozesz wykonac takiego ruchu!");
    }
  }

}
