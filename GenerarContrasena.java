import java.util.Random;

public class GenerarContrasena {
    public static void main(String[] args) {
        Random rand = new Random();
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
        String contrasena = "";

        for (int i = 0; i < 8; i++) {
            int indice = rand.nextInt(caracteres.length());
            contrasena += caracteres.charAt(indice);
        }

        System.out.println("Contraseña aleatoria: " + contrasena);
    }
}