/**
 * @author Fernanda Nicole Cardenas Buruan
 */
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];

        for (int f = 0; f < 5; f++) {
            for (int c = 0; c < 5; c++) {
                System.out.print("Ingrese el valor para [" + f + "][" + c + "]: ");
                matriz[f][c] = sc.nextInt();
            }
        }

        int mayor = matriz[0][0];
        int menor = matriz[0][0];

        for (int f = 0; f < 5; f++) {
            for (int c = 0; c < 5; c++) {
                if (matriz[f][c] > mayor) {
                    mayor = matriz[f][c];
                }
                if (matriz[f][c] < menor) {
                    menor = matriz[f][c];
                }
            }
        }

        System.out.println("\nMayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);
    }
}
