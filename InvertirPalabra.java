import java.util.Scanner;

public class InvertirPalabra {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa una palabra:");
        String palabraOriginal = sc.nextLine();

        // Creamos un objeto StringBuilder con la palabra original
        StringBuilder sb = new StringBuilder(palabraOriginal);

        String palabraInvertida = sb.reverse().toString();

        System.out.println("Palabra original: " + palabraOriginal);
        System.out.println("Palabra invertida: " + palabraInvertida);

        sc.close();
    }
}
