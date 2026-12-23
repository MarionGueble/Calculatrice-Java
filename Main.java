import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== CALCULATRICE JAVA =====");
        System.out.println("1. Addition");
        System.out.println("2. Soustraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Quitter");

        System.out.print("Choisissez une option : ");
        int choix = scanner.nextInt();

        System.out.println("Vous avez choisi l'option : " + choix);

        scanner.close();
    }
}