package calculadorav1.modelo;

public class Multiplicacion extends OperacionMatematica
{
    // Clase hija de operacion matematica, encargada de realizar multiplicacion con los numeros

    // Sobre escritura del metodo de ejecucion
    @Override
    public double ejecutar()
    {
        return numeroOperadoA * numeroOperadoB;
    }
    public Multiplicacion(double numeroOperadoA, double numeroOperadoB){
        super(numeroOperadoA, numeroOperadoB);
    }
}