/**
 * @author Fernanda Nicole Cardenas Buruan
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int sumaTotal = 0;

        for (int f = 0; f < 4; f++) {
            for (int c = 0; c < 4; c++) {
                System.out.print("Ingrese el valor para [" + f + "][" + c + "]: ");
                matriz[f][c] = sc.nextInt();
                sumaTotal += matriz[f][c];
            }
        }

        System.out.println("\nSuma total de todos los elementos: " + sumaTotal);
    }
}
