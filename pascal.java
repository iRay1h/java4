import java.util.Scanner;

public class pascal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el número de filas: ");
        int n = sc.nextInt();

        for (int fila = 0; fila < n; fila++) {
            int valor = 1;
            for (int espacio = 0; espacio < n - fila - 1; espacio++) {
                System.out.print(" ");
            }
            for (int col = 0; col <= fila; col++) {
                System.out.print(valor + " ");
                valor = valor * (fila - col) / (col + 1);
            }
            System.out.println();
        }
        sc.close();
    }
}
