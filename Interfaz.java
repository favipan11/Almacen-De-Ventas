import javax.swing.*;

public class Interfaz {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Bienvenido al sistema de ventas");

        //  días
        int day = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite el número de días de ventas"));

        int ventas[] = new int[day];
        int total = 0;

        //  ventas
        for (int pos = 0; pos < day; pos++) {
            int x = pos + 1;
            int venta = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite el valor de la venta del día " + x));
            ventas[pos] = venta;
            total += venta;
        }

        //  iniciar ventas
        int ventaMayor = ventas[0], diaMayor = 1;
        int ventaMenor = ventas[0], diaMenor = 1;

        //  mayor y menor
        for (int i = 1; i < ventas.length; i++) {
            if (ventas[i] > ventaMayor) {
                ventaMayor = ventas[i];
                diaMayor = i + 1;
            }
            if (ventas[i] < ventaMenor) {
                ventaMenor = ventas[i];
                diaMenor = i + 1;
            }
        }

        // Promedio
        double promedio = total / day;

        // Mostrar resultados
        JOptionPane.showMessageDialog(null,
                " INFORME DE VENTAS \n\n" +
                        " Total de ingresos recibidos: $" + total +
                        "\n Día con mayor venta: Día " + diaMayor +
                        "\n Valor de la venta más alta: $" + ventaMayor +
                        "\n Día con menor venta: Día " + diaMenor +
                        "\n Valor de la venta más baja: $" + ventaMenor +
                        "\n Promedio de ventas: $" + String.format("%.2f", promedio)
        );

        int diaBuscar = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite el día que desea consultar (1 - " + day + "):"));
        JOptionPane.showMessageDialog(null, "🔎 La venta del día " + diaBuscar + " fue: $" + ventas[diaBuscar
        -1]);
    }
}
