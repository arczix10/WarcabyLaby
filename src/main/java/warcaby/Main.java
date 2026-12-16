package warcaby;

import java.io.IOException;
import java.util.Scanner;

/**
 * Głowna klasa uruchomieniowa aplikacji.
 */
public class Main {
  /**
   * Głowna metoda uruchomienia aplikacji.
   */
  public static void main() {
    Scanner scanner = new Scanner(System.in);
    String choice;

    //Tutaj wymuszamy uzytkownika do zdecydowania czy chce dolaczyc do gry lub
    //czy chce gre utworzyć
    while (true) {
      System.out.println("wybierz 1 jeżeli chcesz stworzyć grę \nwybierz 2 jeżeli chcesz dołączyć do gry");
      choice = scanner.nextLine();
      if (choice.equals("1") || choice.equals("2")) {
        break;
      } else {
        System.out.println("Podaj 1, albo 2!");
      }
    }

    if (choice.equals("1")) {
      GameServer gameServer = new GameServer();
      //Kiedy zakladamy gre tworzymy automatycznie server potrzebujemy watku poniewaz
      //metoda accept() blokuje dzialanie programu az nie polaczy sie uzytkownik,
      //wowczas program sie
      //zawiesi bo chcemy polaczyc sie z tego urzadzenia ktore serwer utworzylo
      Thread serverThread = new Thread(() -> {
        try {
          gameServer.start();
        } catch (IOException e) {
          e.printStackTrace();
        }
      });
      serverThread.start();

      GameClient gameClient = new GameClient();

      try {
        gameClient.connect("localhost", 5000);
        gameClient.receiveMessage();

        while (gameClient.isGameRunning()) {
          String ruch = scanner.nextLine();
          gameClient.sendMove(ruch);
        }

      } catch (IOException e) {
        e.printStackTrace();
      }
    } else if (choice.equals("2")) {
      if (choice.equals("2")) {

        System.out.println("Podaj IP hosta:");
        String ip = scanner.nextLine();

        GameClient client = new GameClient();

        try {
          client.connect(ip, 5000);
          client.receiveMessage();
          while (client.isGameRunning()) {
            String ruch = scanner.nextLine();
            client.sendMove(ruch);
          }

        } catch (IOException e) {
          System.out.println("Nie udało się połączyć z serwerem!");
        }
      }
    } else {
      //nigdy nie powinien sie wydarzyc ten fragment kodu
      System.out.println("Nieprzewidziany blad - Koniec programu!");
    }
  }
}
