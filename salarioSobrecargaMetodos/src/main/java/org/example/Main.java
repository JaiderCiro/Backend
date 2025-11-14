package org.example;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Instanciar clases y clase Decimalformat
        Scanner scanner=new Scanner(System.in);
        DecimalFormat decimalFormat =new DecimalFormat("0,000.0");

        //Definir variables
        float salBasico, salNeto=0,pordescuento;
        double porImpuesto;
        byte opcion;

        //Leer el salario basico
        System.out.print("¿Cuál es el salario basico? ");
        salBasico=scanner.nextFloat();

        //Instanciar clase salario
        Salario salario=new Salario(salBasico);

        do {
            System.out.println("\n\t Tpos de salarios");
            System.out.println("1. Salario termino indefinido");
            System.out.println("2. Salario por prestacion de servicio");
            System.out.println("3. Salario Integral");
            System.out.println("4. Salir");
            System.out.println("  Seleciona entre 1 y 4");
            opcion= scanner.nextByte();
            switch (opcion){
                case 1: salNeto=salario.calcularSalarioNeto();
                    System.out.println("\n El salario neto a termino indefinido es" +salNeto);
                    break;
                case 2: System.out.println("Ingrese el porcentaje de las deducciones");
                        pordescuento=scanner.nextFloat();
                        salBasico=salario.calcularSalarioNeto(pordescuento);
                        System.out.println("\n El salario neto por prestacion de servicio es: " + salNeto);
                        break;
                case 3: if (salBasico >= 10 * 1423500) {
                    System.out.print("Ingrese el porcentaje de impuesto: ");
                    porImpuesto=scanner.nextDouble();
                    salNeto=salario.calcularSalarioNeto(porImpuesto);
                    System.out.println("\n El salario integral es: " + decimalFormat.format(salNeto));
                    break;

                } else
                    System.out.println("Menos de 10 minimos, no salario integral");
                break;
            }//fin switch

        } while (opcion != 4);

    }
}