package warcaby;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Serwer gry zarzadzajacy polaczeniami graczy i przebiegiem partii.
 */

public class GameServer {
  private GameController controller;
  private ServerSocket serverSocket;
  private ClientHandler player1;
  private ClientHandler player2;

  /**
   * Uruchamia serwer, oczekuje na dwoch graczy i rozpoczyna gre.
   */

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
    player1.sendMessage(controller.getGame().getBoard().printBoard());
    player2.sendMessage(controller.getGame().getBoard().printBoard());

    // Odrzucamy kolejnych graczy
    while (!serverSocket.isClosed()) 
    {
    try 
    {
      Socket extraPlayer = serverSocket.accept();

      PrintWriter out = new PrintWriter(extraPlayer.getOutputStream(), true);
      out.println("ROOM_FULL");
      extraPlayer.close();

    } 

    catch (IOException e) 
    {
      if (serverSocket.isClosed()) 
      {
          System.out.println("Serwer zostal zamkniety.");
          break;
      }

      e.printStackTrace();
    }
  }
  }


  /**
   * Przetwarza tekstowy ruch gracza i rozsyła wynik do obu klientow.
   *
   * @param text   ruch wpisany przez gracza.
   * @param color  kolor gracza wykonujacego ruch.
   * @param sender watek klienta wysylajacego ruch.
   */

  public void handleMove(String text, Color color, ClientHandler sender) {

    if (text.equals("QUIT")) {
      endGame();
      return;
    }

    // Usuwamy myslnik i zmienamy na duza litere, np. z "a1-b1" robi "A1B1"
    text = text.toUpperCase().replace("-", "");
    if (text.length() != 4) {
      sender.sendMessage("Zly format, Wpisz np. A3-B4");
      return;
    }


    if (controller.getGame().getCurrentTurn() != color) {
      sender.sendMessage("Nie twoja tura!");
      return;
    }


    // Zamieniamy litery kolumn na indeksy 0-7 (odejmujac 'A') oraz znaki wierszy na cyfry
    int fromCol = text.charAt(0) - 'A';
    int fromRow = Character.getNumericValue(text.charAt(1));
    int toCol = text.charAt(2) - 'A';
    int toRow = Character.getNumericValue(text.charAt(3));

    // Sprawdzamy czy podane pole miesci sie na planszy 8x8
    if (fromCol < 0 || fromCol > 7 || fromRow < 0 || fromRow > 7
            || toCol < 0 || toCol > 7 || toRow < 0 || toRow > 7) {
      sender.sendMessage("Pole poza plansza, Uzyj liter A-H oraz cyfr 0-7.");
      return;
    }

    Move move = new Move(fromCol, fromRow, toCol, toRow);
    // Sprawdzamy ruch na serwerze - jesli jest git, wysylamy info do obu graczy
    if (controller.makeMove(move, color)) {
      String board = controller.getGame().getBoard().printBoard();
      player1.sendMessage("Gracz " + color + " ruszyl sie: " + text);
      player1.sendMessage(board);
      player2.sendMessage("Gracz " + color + " ruszyl sie: " + text);
      player2.sendMessage(board);
    } else {
      sender.sendMessage("Nie mozesz wykonac takiego ruchu!");
    }

    if (controller.getGame().isGameOver()) {
      System.out.println("Jeden z graczy stracil wszystkie pionki!");
      endGame();
    }
  }


  /**
  * Metoda ktora konczy gre, zostanie wywolana gdy ktorys z graczy wpisze fraze "quit".
  */
  public void endGame() {
    controller.getGame().setGameOver();
    player1.sendMessage("GAME_OVER");
    player2.sendMessage("GAME_OVER");

    try {
      player1.socket.close();
      player2.socket.close();
      serverSocket.close();
    } catch (IOException e) {
      e.printStackTrace();
    }

    System.out.println("Gra zostala zakonczona!");
  }
}
