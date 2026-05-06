public class Main {
    public static void main(String[] args) {
        System.out.println("========== SECCIÓN 1: BLOQUES TRY/CATCH ==========");
        Seccion1ManejoExcepciones s1 = new Seccion1ManejoExcepciones();
        s1.ejercicio1_1();
        s1.ejercicio1_2();
        s1.ejercicio1_3("abc"); // Falla por formato (letras en vez de número)
        s1.ejercicio1_3("0");   // Falla por división por cero

        System.out.println("\n========== SECCIÓN 2: PREVENCIÓN DE ERRORES ==========");
        Seccion2PrevencionErrores s2 = new Seccion2PrevencionErrores();
        s2.ejecutarEjercicios();

        System.out.println("\n========== SECCIÓN 3: EXCEPCIONES PERSONALIZADAS ==========");
        Seccion3ExcepcionesPersonalizadas s3 = new Seccion3ExcepcionesPersonalizadas();
        s3.ejecutarEjercicios();

        System.out.println("\n========== SECCIÓN 4: AUTOMATIZACIÓN DE RECURSOS ==========");
        Seccion4Recursos s4 = new Seccion4Recursos();
        s4.ejecutarEjercicios();
    }
}