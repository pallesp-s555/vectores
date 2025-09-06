import java.util.Scanner;

public class EjerciciosVectores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE EJERCICIOS ---");
            System.out.println("1. Ingresar 5 números y mostrarlos");
            System.out.println("2. Leer 8 números y buscar uno");
            System.out.println("3. Mostrar 6 números en orden inverso");
            System.out.println("4. Contar pares e impares entre 10 números");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    ejercicio1(scanner);
                    break;
                case 2:
                    ejercicio2(scanner);
                    break;
                case 3:
                    ejercicio3(scanner);
                    break;
                case 4:
                    ejercicio4(scanner);
                    break;
                case 0:
                    System.out.println("¡Gracias por usar el programa!");
                    break;
                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }

        } while (opcion != 0);
    }

    // Ejercicio 1
    public static void ejercicio1(Scanner scanner) {
        int[] numeros = new int[5];
        System.out.println("\nEjercicio 1: Ingresa 5 números");

        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Números ingresados:");
        for (int num : numeros) {
            System.out.println(num);
        }
    }

    // Ejercicio 2
    public static void ejercicio2(Scanner scanner) {
        int[] numeros = new int[8];
        System.out.println("\nEjercicio 2: Ingresa 8 números");

        for (int i = 0; i < 8; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("Ingresa un número a buscar: ");
        int buscar = scanner.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < 8; i++) {
            if (numeros[i] == buscar) {
                System.out.println("Número encontrado en la posición: " + i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Número no encontrado.");
        }
    }

    // Ejercicio 3
    public static void ejercicio3(Scanner scanner) {
        int[] numeros = new int[6];
        System.out.println("\nEjercicio 3: Ingresa 6 números");

        for (int i = 0; i < 6; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Números en orden inverso:");
        for (int i = 5; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }

    // Ejercicio 4
    public static void ejercicio4(Scanner scanner) {
        int[] numeros = new int[10];
        int pares = 0, impares = 0;
        System.out.println("\nEjercicio 4: Ingresa 10 números");

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();

            if (numeros[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
    }
}
