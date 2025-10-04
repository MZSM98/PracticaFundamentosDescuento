package com.eurobank.mavenproject1;
import java.util.Scanner;
import java.text.DecimalFormat;

public class Mavenproject1 {
    
    public static void main(String[] args) {
        
        int cantidadProductos;
        float montoCompra;
        String continuar;
        
        System.out.println("Calculo de Descuentos\n");
        
        Scanner entrada = new Scanner(System.in);
        
        do {
            montoCompra = leerMontoValido(entrada);
            
            cantidadProductos = leerCantidadValida(entrada);
            
            int porcentajeDescuento = calcularDescuento(montoCompra, cantidadProductos);
            float importeDescuento = montoCompra * porcentajeDescuento / 100;
            
            System.out.println("El Descuento seria de: " + porcentajeDescuento + "%");
            System.out.println("Importe del descuento: $" + String.format("%.2f", importeDescuento) + "\n");
            
            System.out.println("¿Desea realizar otro calculo? (s/n) para salir ingrese cualquier caracter:");
            continuar = entrada.next().toLowerCase();
            System.out.println();
            
        } while (continuar.equals("s") || continuar.equals("si") || continuar.equals("sí"));
        
        System.out.println("Programa finalizado.");
        entrada.close();
    }
    
    private static float leerMontoValido(Scanner entrada) {
        float monto = -1;
        boolean esValido = false;
        
        while (!esValido) {
            System.out.println("Ingrese el monto de compra (hasta 2 decimales):");
            
            if (entrada.hasNextFloat()) {
                monto = entrada.nextFloat();
                
                if (monto < 0) {
                    System.out.println("Error: El monto no puede ser negativo. Intente nuevamente.");
                    continue;
                }
                
                DecimalFormat df = new DecimalFormat("#.##");
                monto = Float.parseFloat(df.format(monto));
                
                esValido = true;
            } else {
                System.out.println("Error: Debe ingresar un numero valido. Intente nuevamente.");
                entrada.next();
            }
        }
        
        return monto;
    }
    
    private static int leerCantidadValida(Scanner entrada) {
        int cantidad = -1;
        boolean esValido = false;
        
        while (!esValido) {
            System.out.println("Ingrese la cantidad de productos comprados:");
            
            if (entrada.hasNextInt()) {
                cantidad = entrada.nextInt();
                
                if (cantidad < 0) {
                    System.out.println("Error: La cantidad no puede ser negativa. Intente nuevamente.");
                    continue;
                }
                
                esValido = true;
            } else {
                System.out.println("Error: Debe ingresar un numero entero valido. Intente nuevamente.");
                entrada.next();
            }
        }
        
        return cantidad;
    }
    
    private static int calcularDescuento(float monto, int productos) {
        
        int descuentoAplicado;
        
        if (monto < 5000 && monto > 0) {
            descuentoAplicado = 0;
        } else if (monto >= 5000 && monto <= 15000 && productos >= 1 && productos <= 3) {
            descuentoAplicado = 5;
        } else if (monto >= 5000 && monto <= 15000 && productos >= 4) {
            descuentoAplicado = 10;
        } else if (monto > 15000 && productos >= 1 && productos <= 5) {
            descuentoAplicado = 15;
        } else if (monto > 15000 && productos >= 6) {
            descuentoAplicado = 35;
        } else {
            descuentoAplicado = 0;
        }
        
        return descuentoAplicado;
    }
}