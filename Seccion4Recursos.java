import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Seccion4Recursos {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 4.1: Manejo de archivos con try-with-resources ---");
        
        // Todo lo que se declare dentro de los paréntesis del try se cerrará automáticamente al finalizar
        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            
            String linea;
            System.out.println("Leyendo archivo...");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            
        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo. ¿Te aseguraste de crear 'personas.txt'?");
            System.out.println("Detalle del error: " + e.getMessage());
        }
    }
}
