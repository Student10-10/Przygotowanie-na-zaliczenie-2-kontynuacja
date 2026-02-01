// Napisz program, który wypisuje liczby Amstronga zakresie od 1 do 100000.

    public class Main {
        public static void main(String[] args) {
            System.out.println("Liczby Armstronga w zakresie 1-100000:");

            for (int liczba = 1; liczba <= 100000; liczba++) {
                int n = liczba; // Kopia liczby do obliczeń
                int suma = 0;

                // Obliczamy liczbę cyfr
                int liczbaCyfr = String.valueOf(liczba).length();

                // Sumujemy cyfry podniesione do potęgi liczby cyfr
                while (n > 0) {
                    int cyfra = n % 10;
                    suma += Math.pow(cyfra, liczbaCyfr);
                    n /= 10;
                }

                // Sprawdzamy, czy suma równa się liczbie
                if (suma == liczba) {
                    System.out.println(liczba);
                }
            }
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // Napisz program, który sprawdza czy podana liczba jest liczbą Amstronga.

    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            // Tworzymy Scanner do wczytania liczby od użytkownika
            Scanner scanner = new Scanner(System.in);

            // Wczytanie liczby
            System.out.print("Podaj liczbę do sprawdzenia: ");
            int liczba = scanner.nextInt();

            // Sprawdzanie, czy liczba jest liczbą Armstronga
            if (isArmstrong(liczba)) {
                System.out.println(liczba + " jest liczbą Armstronga.");
            } else {
                System.out.println(liczba + " nie jest liczbą Armstronga.");
            }

            // Zamykamy scanner
            scanner.close();
        }

        // Funkcja sprawdzająca, czy liczba jest liczbą Armstronga
        public static boolean isArmstrong(int liczba) {
            int n = liczba; // Kopia liczby do obliczeń
            int suma = 0;

            // Obliczamy liczbę cyfr
            int liczbaCyfr = String.valueOf(liczba).length();

            // Sumujemy cyfry podniesione do potęgi liczby cyfr
            while (n > 0) {
                int cyfra = n % 10;
                suma += Math.pow(cyfra, liczbaCyfr);  // Potęgowanie cyfry
                n /= 10;  // Usuwamy ostatnią cyfrę
            }

            // Sprawdzamy, czy suma cyfr podniesionych do odpowiedniej potęgi równa się liczbie
            return suma == liczba;
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // Napisz program, który sprawdzi, czy podany numer jest prawidłowym numerem ISBN10, czy nie.

    import java.util.Scanner;

    public class ISBNValidator {

        public static void main(String[] args) {
            // Tworzymy Scanner do wczytania numeru ISBN
            Scanner scanner = new Scanner(System.in);

            // Wczytujemy numer ISBN-10
            System.out.print("Podaj numer ISBN-10: ");
            String isbn = scanner.nextLine();

            // Sprawdzamy, czy numer ISBN jest prawidłowy
            if (isValidISBN10(isbn)) {
                System.out.println(isbn + " jest prawidłowym numerem ISBN-10.");
            } else {
                System.out.println(isbn + " nie jest prawidłowym numerem ISBN-10.");
            }

            // Zamykamy scanner
            scanner.close();
        }

        // Funkcja do weryfikacji numeru ISBN-10
        public static boolean isValidISBN10(String isbn) {
            // Sprawdzamy, czy numer ma dokładnie 10 znaków
            if (isbn.length() != 10) {
                return false;
            }

            int sumaKontrolna = 0;

            // Iterujemy przez pierwsze 9 cyfr
            for (int i = 0; i < 9; i++) {
                char c = isbn.charAt(i);

                // Sprawdzamy, czy znak jest cyfrą
                if (!Character.isDigit(c)) {
                    return false;
                }

                int cyfra = c - '0';  // Zamieniamy znak na cyfrę
                sumaKontrolna += cyfra * (10 - i);  // Mnożymy przez wagę
            }

            // Sprawdzamy ostatnią cyfrę (może to być cyfra lub 'X')
            char ostatniZnak = isbn.charAt(9);
            int ostatniaCyfra;

            if (ostatniZnak == 'X') {
                ostatniaCyfra = 10;  // 'X' oznacza 10
            } else if (Character.isDigit(ostatniZnak)) {
                ostatniaCyfra = ostatniZnak - '0';  // Zamieniamy na cyfrę
            } else {
                return false;  // Ostatni znak musi być cyfrą lub 'X'
            }

            sumaKontrolna += ostatniaCyfra;

            // Jeśli suma kontrolna jest podzielna przez 11, numer ISBN jest prawidłowy
            return sumaKontrolna % 11 == 0;
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // Napisz program, który  sprawdzi, czy podany numer jest prawidłowym numerem ISBN13, czy nie.

    import java.util.Scanner;

    public class ISBN13Validator {

        public static void main(String[] args) {
            // Tworzymy Scanner do wczytania numeru ISBN
            Scanner scanner = new Scanner(System.in);

            // Wczytujemy numer ISBN-13
            System.out.print("Podaj numer ISBN-13: ");
            String isbn = scanner.nextLine();

            // Sprawdzamy, czy numer ISBN jest prawidłowy
            if (isValidISBN13(isbn)) {
                System.out.println(isbn + " jest prawidłowym numerem ISBN-13.");
            } else {
                System.out.println(isbn + " nie jest prawidłowym numerem ISBN-13.");
            }

            // Zamykamy scanner
            scanner.close();
        }

        // Funkcja do weryfikacji numeru ISBN-13
        public static boolean isValidISBN13(String isbn) {
            // Sprawdzamy, czy numer ma dokładnie 13 znaków
            if (isbn.length() != 13) {
                return false;
            }

            int sumaKontrolna = 0;

            // Iterujemy przez wszystkie cyfry numeru ISBN
            for (int i = 0; i < 13; i++) {
                char c = isbn.charAt(i);

                // Sprawdzamy, czy znak jest cyfrą
                if (!Character.isDigit(c)) {
                    return false;
                }

                int cyfra = c - '0';  // Zamieniamy znak na cyfrę

                // Jeśli cyfra znajduje się na parzystej pozycji, mnożymy przez 3
                if (i % 2 == 0) {
                    sumaKontrolna += cyfra;  // Na pozycjach 1, 3, 5, ... (indeksach 0, 2, 4...)
                } else {
                    sumaKontrolna += 3 * cyfra;  // Na pozycjach 2, 4, 6, ... (indeksach 1, 3, 5...)
                }
            }

            // Suma kontrolna musi być podzielna przez 10
            return sumaKontrolna % 10 == 0;
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // Napisz program, który sprawdzi, czy dana liczba jest liczbą proniczną, czy nie.

    import java.util.Scanner;

    public class PronicNumber {

        public static void main(String[] args) {
            // Tworzymy scanner do wczytania liczby
            Scanner scanner = new Scanner(System.in);

            // Wczytujemy liczbę od użytkownika
            System.out.print("Podaj liczbę do sprawdzenia: ");
            int liczba = scanner.nextInt();

            // Sprawdzamy, czy liczba jest liczbą proniczną
            if (isPronic(liczba)) {
                System.out.println(liczba + " jest liczbą proniczną.");
            } else {
                System.out.println(liczba + " nie jest liczbą proniczną.");
            }

            // Zamykamy scanner
            scanner.close();
        }

        // Funkcja sprawdzająca, czy liczba jest liczbą proniczną
        public static boolean isPronic(int liczba) {
            int n = 0;

            // Sprawdzamy, czy liczba jest liczbą proniczną
            while (n * (n + 1) <= liczba) {
                if (n * (n + 1) == liczba) {
                    return true;  // Liczba jest liczbą proniczną
                }
                n++;
            }

            return false;  // Liczba nie jest liczbą proniczną
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // Napisz program, który sprawdzi, czy dana liczba jest liczbą twardą, czy nie.

    import java.util.Scanner;

    public class HarshadNumber {

        public static void main(String[] args) {
            // Tworzymy scanner do wczytania liczby
            Scanner scanner = new Scanner(System.in);

            // Wczytujemy liczbę od użytkownika
            System.out.print("Podaj liczbę do sprawdzenia: ");
            int liczba = scanner.nextInt();

            // Sprawdzamy, czy liczba jest liczbą twardą
            if (isHarshad(liczba)) {
                System.out.println(liczba + " jest liczbą twardą.");
            } else {
                System.out.println(liczba + " nie jest liczbą twardą.");
            }

            // Zamykamy scanner
            scanner.close();
        }

        // Funkcja sprawdzająca, czy liczba jest liczbą twardą
        public static boolean isHarshad(int liczba) {
            int sumaCyfr = 0;
            int temp = liczba;

            // Obliczamy sumę cyfr liczby
            while (temp > 0) {
                sumaCyfr += temp % 10;
                temp /= 10;
            }

            // Sprawdzamy, czy liczba jest podzielna przez sumę swoich cyfr
            return liczba % sumaCyfr == 0;
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // Napisz program, który sprawdzi, czy podana liczba jest deficytowa, czy nie.

    import java.util.Scanner;

    public class DeficientNumber {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Wczytujemy liczbę od użytkownika
            System.out.print("Podaj liczbę do sprawdzenia: ");
            int liczba = scanner.nextInt();

            // Sprawdzamy, czy liczba jest deficytowa
            if (isDeficient(liczba)) {
                System.out.println(liczba + " jest liczbą deficytową.");
            } else {
                System.out.println(liczba + " nie jest liczbą deficytową.");
            }

            scanner.close();
        }

        // Funkcja sprawdzająca, czy liczba jest deficytowa
        public static boolean isDeficient(int liczba) {
            int sumaDzielnikow = 0;

            // Obliczamy sumę dzielników właściwych liczby
            for (int i = 1; i < liczba; i++) {
                if (liczba % i == 0) {
                    sumaDzielnikow += i;
                }
            }

            // Liczba jest deficytowa, jeśli suma dzielników < liczba
            return sumaDzielnikow < liczba;
        }
    }
--------------------------------------------------------------------------------------------------------------------------------------------------------
    // 