public class Seccion1ManejoExcepciones {

    public void ejercicio1_1() {
        System.out.println("--- Ejercicio 1.1: Bloques try/catch y captura de información ---");
        try {
            String texto = "abc";
            int numero = Integer.parseInt(texto);
            System.out.println("El número es: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("¡Error capturado!");
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Tipo de excepción: " + e.getClass().getName());
        }
    }

    public void ejercicio1_2() {
        System.out.println("\n--- Ejercicio 1.2: El bloque finally ---");
        try {
            int division = 10 / 0; // Esto lanza ArithmeticException
            System.out.println("Resultado: " + division);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        } finally {
        
            System.out.println("Limpieza final");
        }
    }

    public void ejercicio1_3(String entrada) {
        System.out.println("\n--- Ejercicio 1.3: Uso de multi-catch ---");
        try {
            int numero = Integer.parseInt(entrada);
            int resultado = 100 / numero;
            System.out.println("El resultado es: " + resultado);
        } catch (NumberFormatException | ArithmeticException e) {
            
            System.out.println("Error de cálculo o conversión");
        }
    }
}