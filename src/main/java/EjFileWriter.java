import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class EjFileWriter {
    public static void main(String[] args) {
//        String nombre = "ejemplo.txt";
//        FileWriter f = null;
//        try {
//            f = new FileWriter(nombre, true);
//            f.write("Creando una línea de texto\r\n");
//            f.write("otra línea más\n");
//        } catch (
//                IOException e) {
//            System.out.println("Error al crear " + nombre);
//        } finally {
//            if (f != null) {
//                try {
//                    f.close();
//                } catch (IOException e) {
//                    System.out.println("Error al cerrar " + nombre);
//                }
//            }
//        }
        String nombre = "tabla.txt";
        PrintWriter fsalida = null;
        try {
            fsalida = new PrintWriter(new BufferedWriter( new FileWriter(nombre)));
            fsalida.println("Tabla del 4");
            for (int i = 1; i <= 10; i++) {
                fsalida.printf("%2d * %2d = %2d\n", i, 4, i*4);
            }
        } catch (IOException e) {
            System.out.println("Error al crear " + nombre);
        } finally {
            fsalida.close();
        }
    }
}
