import javax.sound.midi.Soundbank;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class EjScaner {
    public static void main(String[] args) {
        int suma = 0;
        int cnt = 0;
        try (Scanner sc = new Scanner(new File("numeros.txt"))) {
            while (sc.hasNextLine()) {
                try {
                    suma += Integer.parseInt(sc.nextLine());
                    cnt++;
                } catch (NumberFormatException e) {
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error> "+e.getMessage());
            throw new RuntimeException(e);
        }
        System.out.println("Media = "+ suma/cnt);
        System.out.println("Suma = " + suma);
    }
}
