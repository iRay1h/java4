import java.util.Scanner;

public class matriz3x3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        System.out.println("Introduce los valores de la matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        int sumaPrincipal = 0;
        int sumaSecundaria = 0;

        for (int i = 0; i < 3; i++) {
            sumaPrincipal += matriz[i][i];
            sumaSecundaria += matriz[i][2 - i];
        }

        System.out.println("Suma diagonal principal: " + sumaPrincipal);
        System.out.println("Suma diagonal secundaria: " + sumaSecundaria);

        sc.close();
    }
}
