import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // MAD LIBZ GAME
        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an adjective (description): ");
        adjective1 = scanner.nextLine();

        System.out.print("Enter a noun (person or place): ");
        noun1 = scanner.nextLine();

        System.out.print("Enter an adjective (description): ");
        adjective2 = scanner.nextLine();

        System.out.print("Enter a verb ending in -ing (action): ");
        verb1 = scanner.nextLine();

        System.out.print("Enter an adjective (description): ");
        adjective3 = scanner.nextLine();

        System.out.println("\nThe man was " + adjective1 + ".");
        System.out.println("He saw a hilarious looking " + noun1 + ".");
        System.out.println("The " + noun1 + " was very " + adjective2);
        System.out.println("They all started " + verb1 + ".");
        System.out.println("They were " + adjective3 + ".");
    }
}