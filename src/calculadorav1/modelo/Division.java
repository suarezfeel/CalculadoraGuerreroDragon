package calculadorav1.modelo;

public class Division extends OperacionMatematica
{
    // Clase hija de operacion matematica, encargada de realizar division con los numeros
    public Division(double numeroOperadoA, double numeroOperadoB)
    {
        super(numeroOperadoA, numeroOperadoB);
    }

    // Sobre escritura del metodo de ejecucion
    @Override
    public double ejecutar()
    {

        // Validacion: Si el numero divisor es 0, se lanza una excepcion aritmetica
        if (numeroOperadoB != 0) {
            return numeroOperadoA/numeroOperadoB;
        }
        else {
            throw new ArithmeticException("No puede dividirse entre 0.");
        }
    }
}