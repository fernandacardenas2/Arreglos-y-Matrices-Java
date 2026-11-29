/**
 * @author Fernanda Nicole Cardenas Buruan
 */
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[12];
        int num;

        for (int i = 0; i < 12; i++) {
            do {
                System.out.print("Ingrese un numero positivo para la posicion " + i + ": ");
                num = sc.nextInt();
                if (num <= 0) {
                    System.out.println("Error: el numero debe ser positivo.");
                }
            } while (num <= 0);

            numeros[i] = num + i;
        }

        System.out.println("\nArreglo resultante:");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}
