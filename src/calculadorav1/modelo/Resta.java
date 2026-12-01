package calculadorav1.modelo;

public class Resta extends OperacionMatematica
{
    // Clase hija de operacion matematica, encargada de realizar resta con los numeros
    public Resta(double numeroOperadoA, double numeroOperadoB)
    {
        super(numeroOperadoA, numeroOperadoB);
    }

    // Sobre escritura del metodo de ejecucion
    @Override
    public double ejecutar()
    {
        return numeroOperadoA - numeroOperadoB;
    }

}