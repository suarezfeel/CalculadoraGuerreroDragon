package calculadorav1.modelo;

public class Suma extends OperacionMatematica
{

    // Clase hija de operacion matematica, encargada de realizar suma con los numeros
    public Suma(double numeroOperadoA, double numeroOperadoB)
    {
        super(numeroOperadoA, numeroOperadoB);
    }

    // Sobre escritura del metodo de ejecucion
    @Override
    public double ejecutar()
    {
        return numeroOperadoA + numeroOperadoB;
    }
}