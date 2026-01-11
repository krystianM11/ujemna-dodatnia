import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Wczytanie liczby od użytkownika
        System.out.print("Podaj liczbę: ");
        int liczba = scanner.nextInt();

        // Sprawdzenie, czy liczba jest dodatnia, ujemna czy równa zero
        if (liczba > 0) {
            System.out.println("Liczba jest dodatnia");
        } else if (liczba < 0) {
            System.out.println("Liczba jest ujemna");
        } else {
            System.out.println("Liczba jest równa zero");
        }

        scanner.close();
    }
}
