/**
 * @author Fernanda Nicole Cardenas Buruan
 */
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][4];

        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 4; c++) {
                System.out.print("Ingrese el valor para [" + f + "][" + c + "]: ");
                matriz[f][c] = sc.nextInt();
            }
        }

        System.out.println("\nMatriz ingresada:");
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 4; c++) {
                System.out.print(matriz[f][c] + "\t");
            }
            System.out.println();
        }
    }
}
