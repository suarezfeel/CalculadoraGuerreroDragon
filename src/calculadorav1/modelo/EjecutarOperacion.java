package calculadorav1.modelo;

import java.util.ArrayList;
import java.util.Arrays;

public class EjecutarOperacion {

    // Clase encargada de ser invocada para realizar las operaciones
    private String expresion;
    private String resultadoFinal;

    public EjecutarOperacion() {
    }

    public EjecutarOperacion(String expresion) {
        this.expresion = expresion;
    }

    public String getExpresion() {
        return expresion;
    }

    public void setExpresion(String expresion) {
        this.expresion = expresion;
    }

    public String getResultadoFinal() {
        return resultadoFinal;
    }

    public String ejecutar(String texto) {
        this.expresion = texto;

        // Separa números y operadores manteniendo el signo negativo unido al número
        String[] separarOperacion = texto.split("(?<=[0-9])(?=[+\\-x/%])|(?<=[0-9][+\\-x/%])");
        ArrayList<String> partes = new ArrayList<>(Arrays.asList(separarOperacion));

        // Primera pasada: Multiplicación, División y Residuo (mayor jerarquía)
        for (int i = 1; i < partes.size(); i += 2) {
            String operacion = partes.get(i);
            if (operacion.equals("x") || operacion.equals("/") || operacion.equals("%")) {
                double numeroA = Double.parseDouble(partes.get(i - 1));
                double numeroB = Double.parseDouble(partes.get(i + 1));
                OperacionMatematica op = null;

                switch (operacion) {
                    case "x":
                        op = new Multiplicacion(numeroA, numeroB); break;
                    case "/":
                        op = new Division(numeroA, numeroB);       break;
                    case "%":
                        op = new Residuo(numeroA, numeroB);        break;
                }

                // Reemplaza "numeroA", "operador", "numeroB" por el resultado
                partes.set(i - 1, String.valueOf(op.ejecutar()));
                partes.remove(i);
                partes.remove(i);
                i -= 2; // Retrocede el índice porque la lista se encogió
            }
        }

        // Segunda pasada: Suma y Resta (menor jerarquía)
        double total = Double.parseDouble(partes.get(0));
        for (int i = 1; i < partes.size(); i += 2) {
            String operacion = partes.get(i);
            double numeroB = Double.parseDouble(partes.get(i + 1));
            OperacionMatematica op = null;

            switch (operacion) {
                case "+":
                    op = new Suma(total, numeroB);  break;
                case "-":
                    op = new Resta(total, numeroB); break;
            }

            if (op != null) {
                total = op.ejecutar();
            }
        }

        // Evita mostrar ".0" si el resultado es entero
        if (total % 1 == 0) {
            resultadoFinal = String.valueOf((long) total);
        }
        else {
            resultadoFinal = String.valueOf(total);
        }

        return resultadoFinal;
    }
}
