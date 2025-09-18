import java.util.Scanner;

public class NumeroCapicua {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int original = num;
        int invertido = 0;

        while (num != 0) {
            int digito = num % 10;
            invertido = invertido * 10 + digito;
            num /= 10;
        }

        if (original == invertido) {
            System.out.println(original + " es capicúa.");
        } else {
            System.out.println(original + " no es capicúa.");
        }

        scanner.close();
    }
}
