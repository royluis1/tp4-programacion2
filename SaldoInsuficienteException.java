// Excepción Checked Personalizada
public class SaldoInsuficienteException extends Exception {
    
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje); // Llama al constructor de la clase padre (Exception)
    }
}