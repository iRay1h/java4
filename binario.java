import java.util.Scanner;

public class binario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("El número debe ser positivo.");
        } else if (numero == 0) {
            System.out.println("Binario: 0");
        } else {
            String binario = "";
            int n = numero;
            while (n > 0) {
                binario = (n % 2) + binario;
                n = n / 2;
            }
            System.out.println("Binario: " + binario);
        }
        sc.close();
    }
}
