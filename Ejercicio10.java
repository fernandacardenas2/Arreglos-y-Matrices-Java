/**
 * @author Fernanda Nicole Cardenas Buruan
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][5];
        int num;

        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 5; c++) {
                System.out.print("Ingrese el numero para Fila " + f + " y Columna " + c + ": ");
                num = sc.nextInt();
                matriz[f][c] = num + (f * c);
            }
        }

        System.out.println("\nMatriz resultante:");
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 5; c++) {
                System.out.print(matriz[f][c] + "\t");
            }
            System.out.println();
        }
    }
}
