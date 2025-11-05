package ejerciciosp406;
import java.util.InputMismatchException;

/**
 *
 * @author Luis Daniel Yepez G
 */
public class ValidacionesVendedor {
    public static void verificarEdad(int edad) {
        try {
            if (edad < 0 || edad > 120) {
                throw new ArithmeticException("La edad no puede ser negativa ni mayor a 120 años");
            }
            if (edad < 18) {
                throw new ArithmeticException("El vendedor debe ser mayor de 18 años");
            }
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
            throw e; 
        } 
        catch (InputMismatchException e) {
            System.out.println("La edad debe ser numérica");
            throw e;
        }
    }
}
