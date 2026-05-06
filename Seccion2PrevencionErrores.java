public class Seccion2PrevencionErrores {

    // Validar entradas y Fallar Rápido (Fail-fast)
    public void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío o ser nulo.");
        }
        
        if (edad < 0) {
            //Mensaje explícito
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }

        System.out.println("Usuario '" + nombre + "' registrado exitosamente con " + edad + " años.");
    }

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 2.1 y 2.2: Metodologías de prevención ---");
        
        // Intentamos registrar un usuario válido
        try {
            registrarUsuario("Lucas", 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }

        // Intentamos registrar un usuario con edad negativa para forzar el error
        try {
            registrarUsuario("Marcos", -5);
        } catch (IllegalArgumentException e) {
            // Captura específica
            System.out.println("Error de validación: " + e.getMessage());
        }
    }
}