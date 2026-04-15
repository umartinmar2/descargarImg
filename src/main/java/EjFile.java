import java.io.File;
import java.io.IOException;

public class EjFile {

    public static void main(String[] args) {
        String nombre = "src/main/java";
        EjFile demo = new EjFile();
        demo.mostrarContenidoDirectorio(new File(nombre));

    }

    public void demoFile(String nombre) throws IOException {
        File fichero = new File(nombre);
        if (fichero.exists()) {
            System.out.println("Nombre: " + fichero.getName());
            System.out.println("\nRuta completa: " + fichero.getAbsolutePath());
            System.out.println("\nTamaño: " + fichero.length() + " bytes");
            if (fichero.isFile()) {
                System.out.println("\nFichero normal");
            } else {
                if (fichero.isDirectory()) {
                    mostrarContenidoDirectorio(fichero);
                }
            }
        } else {
            throw new IOException("El fichero " + nombre + " no existe");
        }
    }

    private void mostrarContenidoDirectorio(File directorio) {
        String[] ficheros = directorio.list();
        int tamFicheros = 0;
        for (int i = 0; i < ficheros.length; i++) {
            System.out.println("\t" + ficheros[i]);
            File f = new File(directorio.getAbsolutePath()+ "/"+ficheros[i]);
            
        }
    }
}
