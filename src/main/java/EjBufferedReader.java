import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class EjBufferedReader {
    public static void main(String[] args) {
        String nombre = "ejemplo.txt";
        try (BufferedReader entrada = new BufferedReader(new FileReader(nombre))) {
            String linea = entrada.readLine();
            while (linea != null) {
                System.out.println(linea);
                linea = entrada.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + nombre);
        }
    }
}
