package ejercicio5.exercise;

import java.util.Scanner;

public class Ejercicio5 {
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int Semanas, dias, horas, HorasMetidasXD;
    System.out.println("Este programa calculara por usted la cantidad de semanas, dias y horas que equivaldran las horas que usted ingrese");
    System.out.print("Por favor, ingrese la cantidad de horas que le gustaria transformar: ");
    HorasMetidasXD = entrada.nextInt();
    Semanas = HorasMetidasXD/168;
    dias = (HorasMetidasXD%168)/24;
    horas = HorasMetidasXD%24;  //es 24 por que son las horas que no alcanzan a crear un dia completo, las q sean menores de esta hora se pasaran como las sobrantes
    System.out.println("Cantidad de semanas: "+ Semanas);
    System.out.println("Cantidad de dias: "+ dias);
    System.out.println("Cantidad de horas: "+ horas);

}
}
