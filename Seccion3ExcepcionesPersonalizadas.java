public class Seccion3ExcepcionesPersonalizadas {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 3.1: Probando Excepción Checked ---");
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        
        try {
            // El compilador obliga a meter esto en un try/catch
            cuenta.retirar(1500); 
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Ejercicio 3.2: Probando Excepción Unchecked ---");
        // Intentamos crear un producto válido
        Producto p1 = new Producto("Teclado", 5000);
        
        // Descomenta la siguiente línea para ver cómo el programa "explota" 
        // y se detiene, ya que el compilador no nos obligó a usar un try/catch aquí.
        
        // Producto p2 = new Producto("Mouse", -200); 
    }
}
