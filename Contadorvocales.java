import java.util.Scanner;

public class Contadorvocales {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Por favor, introduce una palabra (sin símbolos, acentos, ni mayúsculas):");
        String palabra = scanner.nextLine();
        
        int vocales = 0;
        int consonantes = 0;
        
        // Usar un bucle para recorrer cada carácter de la palabra
        for (int i = 0; i < palabra.length(); i++) {
            char caracter = palabra.charAt(i);
            
            // Verificar si el carácter es una vocal
            if (caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o' || caracter == 'u') {
                vocales++;
            } else {
                consonantes++;
            }
        }
        
        System.out.println("La palabra '" + palabra + "' contiene:");
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
        
        scanner.close();
    }
}