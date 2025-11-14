package org.example;

public class Salario {
    private float salMinimo=1423500;
    private float valAuxTransporte= 200000;
    private float salNeto;
    private float salBasico;

    //Constructor
    public Salario(float salBasico) {
        this.salBasico = salBasico;
    }

    //Sobrecarga uno salario a termino indefinido
    public float calcularSalarioNeto(){
        float deducciones, auxTransporte = 0;
        if (salBasico <= 4 * salMinimo) {
            deducciones = salBasico * 8/100;

            if (salBasico <= 2 * salMinimo)
                auxTransporte = valAuxTransporte;

        } else
            deducciones = salBasico * 9/100;
        salNeto = salBasico - deducciones + auxTransporte;
        return  salNeto;
    }

    //Sobrecarga dos salario por prestacion de servicio
    public float calcularSalarioNeto(float porDescuento){

        float descuento=salBasico * porDescuento/100;
        salNeto=salBasico - descuento;
        return salNeto;
    }

    //Sobrecarga tres salario integral
    public float calcularSalarioNeto(double porImpuesto){

        float impuesto=salBasico * (float)porImpuesto/100,deducciones;
        deducciones=salBasico * 9/100;
        salNeto=salBasico - impuesto - deducciones;
        return salNeto;
    }
}
