package calculadorav1.modelo;

public abstract class OperacionMatematica
{
    // Atributos de clase abstracta que heredan sus clases hijas
    protected double numeroOperadoA;
    protected double numeroOperadoB;
    public abstract double ejecutar();

    // Constructor del padre que heredan sus hijos con super
    public OperacionMatematica(double numeroOperadoA, double numeroOperadoB)
    {
        this.numeroOperadoA = numeroOperadoA;
        this.numeroOperadoB = numeroOperadoB;
    }
}