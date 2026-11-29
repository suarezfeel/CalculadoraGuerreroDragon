package calculadorav1.modelo;

public class Multiplicacion extends OperacionMatematica
{
    @Override
    public double ejecutar()
    {
        return numeroOperadoA * numeroOperadoB;
    }
    public Multiplicacion(double numeroOperadoA, double numeroOperadoB){
        super(numeroOperadoA, numeroOperadoB);
    }
}