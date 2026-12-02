/*
Realizar un programa en Java para la tienda “Las Tres BBB” que cuenta con 12 vendedores. Dicha
tienda vende tres artículos: Zapato, Vestido y Pantalón. Se cuenta con los siguientes datos de entrada:
Código, apellido, nombre, cantidad vendida (Zapato, Vestido y Pantalón) y precio unitario (Zapato,
Vestido y Pantalón) y sueldo base que es igual a 250 bs. Que calcule total vendido por artículos, cantidad
de vendedor que recibió la comisión del 15% y del 10%. Para calcular las comisiones se considera los
siguientes:
a. Si la venta es mayor a 750.000 pero menor a 1.750.000, se le otorgara una comisión del 5%.
b. Si la venta es mayor o igual a 1.750.000 pero menor a 3.500.000, se le otorgara una comisión del
10%.
c. Si la venta es mayor o igual a 3.500.000, se le otorgara una comisión del 15%.
Se desea imprimir por vendedor: código, apellido, nombre, sueldo base, comisión y sueldo neto. Por la
tienda: Porcentaje de vendedores que recibieron la comisión del 5%, 10%, 15% y que no recibieron la
comisión y cantidad de vendedores que recibieron la comisión del 5%, 10%, 15% y que no recibieron
la comisión y total vendido.

Jesús Andueza   28.064.979
Jesús Rivas     31.212.830
*/

package com.mycompany.taller;

import javax.swing.JOptionPane;

public class Taller
{

    static int NUM_VENDEDORES = 12;
    static double SUELDO_BASE = 250.0;

    static double totalVendidoZ = 0;
    static double totalVendidoV = 0;
    static double totalVendidoP = 0;
    static double totalVendidoTienda = 0;

    static int cantCom5 = 0;
    static int cantCom10 = 0;
    static int cantCom15 = 0;
    static int cantSinCom = 0;

    static String pedirTexto(String mensaje)
    {
        String texto = JOptionPane.showInputDialog(mensaje);
        if (texto == null)
        {
            JOptionPane.showMessageDialog(null, "Programa cancelado.");
            System.exit(0);
        }
        return texto.trim();
    }

    static int leerEntero(String mensaje)
    {
        while (true)
        {
            String texto = pedirTexto(mensaje);
            try
            {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e)
            {
                JOptionPane.showMessageDialog(null, "Escribe un número entero válido.");
            }
        }
    }

    static double leerDecimal(String mensaje)
    {
        while (true)
        {
            String texto = pedirTexto(mensaje).replace(",", ".");
            try
            {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e)
            {
                JOptionPane.showMessageDialog(null, "Escribe un número válido (ejemplo: 4.99 o 4,99).");
            }
        }
    }

    public static void main(String[] args)
    {

        for (int i = 1; i <= NUM_VENDEDORES; i++)
        {
            String codigo = pedirTexto("Vendedor #" + i + " - Código:");
            String apellido = pedirTexto("Vendedor #" + i + " - Apellido:");
            String nombre = pedirTexto("Vendedor #" + i + " - Nombre:");

            int cantZ = leerEntero("Vendedor #" + i + " - Cantidad vendida de zapatos:");
            double precioZ = leerDecimal("Vendedor #" + i + " - Precio unitario de zapatos:");

            int cantV = leerEntero("Vendedor #" + i + " - Cantidad vendida de vestidos:");
            double precioV = leerDecimal("Vendedor #" + i + " - Precio unitario de vestidos:");

            int cantP = leerEntero("Vendedor #" + i + " - Cantidad vendida de pantalones:");
            double precioP = leerDecimal("Vendedor #" + i + " - Precio unitario de pantalones:");

            double ventaZ = cantZ * precioZ;
            double ventaV = cantV * precioV;
            double ventaP = cantP * precioP;
            double ventaTotal = ventaZ + ventaV + ventaP;

            totalVendidoZ += ventaZ;
            totalVendidoV += ventaV;
            totalVendidoP += ventaP;
            totalVendidoTienda += ventaTotal;

            double porcComision = 0;

            if (ventaTotal > 750000 || ventaTotal < 1750000)
            {
                porcComision = 0.05;
                cantCom5++;
            }
            else if (ventaTotal >= 1750000 || ventaTotal < 3500000)
            {
                porcComision = 0.10;
                cantCom10++;
            }
            else if (ventaTotal >= 3500000)
            {
                porcComision = 0.15;
                cantCom15++;
            }
            else
            {
                porcComision = 0.0;
                cantSinCom++;
            }

            double comisionGanada = ventaTotal * porcComision;
            double sueldoNeto = SUELDO_BASE + comisionGanada;

            String reporteVendedor = 
                    (
                        "=== VENDEDOR #" + i + " ===\n"
                        + "Código: " + codigo + "\n"
                        + "Apellido y Nombre: " + apellido + ", " + nombre + "\n"
                        + "Sueldo Base: " + String.format("%.2f", SUELDO_BASE) + " Bs.\n"
                        + "Comisión (" + (int) (porcComision * 100) + "%): " + String.format("%.2f", comisionGanada) + " Bs.\n"
                        + "Sueldo Neto: " + String.format("%.2f", sueldoNeto) + " Bs."
                    );
                    

            JOptionPane.showMessageDialog(null, reporteVendedor);
        }

        double porc5 = (cantCom5 * 100.0) / NUM_VENDEDORES;
        double porc10 = (cantCom10 * 100.0) / NUM_VENDEDORES;
        double porc15 = (cantCom15 * 100.0) / NUM_VENDEDORES;
        double porcSin = (cantSinCom * 100.0) / NUM_VENDEDORES;

        String reporteTienda = 
                (
                    "=== TIENDA 'LAS TRES BBB' ===\n\n"
                    + "Total vendido Zapatos: " + String.format("%.2f", totalVendidoZ) + " Bs.\n"
                    + "Total vendido Vestidos: " + String.format("%.2f", totalVendidoV) + " Bs.\n"
                    + "Total vendido Pantalones: " + String.format("%.2f", totalVendidoP) + " Bs.\n"
                    + "Total general vendido: " + String.format("%.2f", totalVendidoTienda) + " Bs.\n\n"
                    + "Sin comisión: " + cantSinCom + " (" + String.format("%.2f", porcSin) + "%)\n"
                    + "Comisión 5%: " + cantCom5 + " (" + String.format("%.2f", porc5) + "%)\n"
                    + "Comisión 10%: " + cantCom10 + " (" + String.format("%.2f", porc10) + "%)\n"
                    + "Comisión 15%: " + cantCom15 + " (" + String.format("%.2f", porc15) + "%)"
                );

        JOptionPane.showMessageDialog(null, reporteTienda);
    }
}