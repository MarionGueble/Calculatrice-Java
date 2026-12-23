import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            try {
                System.out.println("\n===== CALCULATRICE JAVA =====");
                System.out.println("1. Addition");
                System.out.println("2. Soustraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Quitter");

                System.out.print("Choisissez une option : ");
                int choix = scanner.nextInt();

                if (choix == 5) {
                    continuer = false;
                    System.out.println("Au revoir !");
                    continue;
                }

                System.out.print("Entrez le premier nombre : ");
                double nombre1 = scanner.nextDouble();

                System.out.print("Entrez le deuxième nombre : ");
                double nombre2 = scanner.nextDouble();

                switch (choix) {
                    case 1:
                        System.out.println("Résultat : " + (nombre1 + nombre2));
                        break;
                    case 2:
                        System.out.println("Résultat : " + (nombre1 - nombre2));
                        break;
                    case 3:
                        System.out.println("Résultat : " + (nombre1 * nombre2));
                        break;
                    case 4:
                        if (nombre2 == 0) {
                            throw new ArithmeticException("Division par zéro impossible.");
                        }
                        System.out.println("Résultat : " + (nombre1 / nombre2));
                        break;
                    default:
                        System.out.println("Option invalide.");
                }

            } catch (ArithmeticException e) {
                System.out.println("Erreur : " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erreur : veuillez entrer des nombres valides.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}