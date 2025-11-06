package ejercicio4.exercise;

import java.util.Scanner;

public class ejercicioCalcularSalario {
public static void main(String[] args) {
    int salario = 1000;
    double valor, dato1=0, l, sumasDeChill = 0;
    Scanner dato = new Scanner(System.in);
    Scanner input = new Scanner(System.in);
    System.out.print("Bienvenido al sistema de salario mensual, por favor ingrese la cantidad de carros que vendio este mes: ");
    valor = dato.nextDouble();
    for (int i=1; i <= valor; i++)
    {
        System.out.println("Ingrese el valor del carro "+ i +" vendido:");
        l = input.nextDouble();
        dato1 = l*0.05;
        sumasDeChill += dato1 + 150;
        }

    sumasDeChill += 1000;
    System.out.println("La cantidad que usted gano este mes por todos los carros que vendio fue de: "+ "$"+sumasDeChill);    
    
    }
}
