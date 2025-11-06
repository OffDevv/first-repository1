package ejercicio8.exercise;

import java.util.Scanner;

//public class Ejercicio8 {
    // public static void main(String[] args) {
    //     //Programa que calcule la raices de una ecuacion cuadratica
    //     Scanner entrada = new Scanner(System.in);
    //     double a,b,c;
    //     double resultadoMasMenosPositivo, resultadoMasMenosNegativo;
    //     System.out.println("Bienvenido al pragrama de calcular las respuestas de una formula cuadratica, ingrese los datos del problema");
    //     System.out.println("la ecuacion debe tener la forma ax^2 + bx + c = 0");
    //     System.out.print("Ingrese a: ");
    //     a = entrada.nextDouble();
    //     System.out.print("Ingrese b: ");
    //     b = entrada.nextDouble();
    //     System.out.print("Ingrese c: ");
    //     c = entrada.nextDouble();
    //     double ParteRaiz = Math.sqrt((Math.pow(b,2)) - 4*a*c);
    //     resultadoMasMenosPositivo = (-b + ParteRaiz)/(2*a);
    //     resultadoMasMenosNegativo = (-b - ParteRaiz)/(2*a);
    //     System.out.println("El resultado de tu operacion es: ");
    //     System.out.println("x1: "+ resultadoMasMenosPositivo);
    //     System.out.println("x2: "+ resultadoMasMenosNegativo);

        

    // }
    public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double a, b, c;
        double resultadoMasMenosPositivo, resultadoMasMenosNegativo;

        System.out.println("Bienvenido al programa para calcular las raíces de una ecuación cuadrática.");
        System.out.println("La ecuación debe tener la forma ax^2 + bx + c = 0");

        System.out.print("Ingrese a: ");
        a = entrada.nextDouble();
        System.out.print("Ingrese b: ");
        b = entrada.nextDouble();
        System.out.print("Ingrese c: ");
        c = entrada.nextDouble();

        double discriminante = Math.pow(b, 2) - 4 * a * c;

        if (a == 0) {
            System.out.println("Esto no es una ecuación cuadrática (a no puede ser 0).");
        } else if (discriminante < 0) {
            System.out.println("La ecuación no tiene soluciones reales (el discriminante es negativo).");
        } else {
            double ParteRaiz = Math.sqrt(discriminante);
            resultadoMasMenosPositivo = (-b + ParteRaiz) / (2 * a);
            resultadoMasMenosNegativo = (-b - ParteRaiz) / (2 * a);

            System.out.println("El resultado de tu operación es:");
            System.out.println("x1: " + resultadoMasMenosPositivo);
            System.out.println("x2: " + resultadoMasMenosNegativo);
        }

        entrada.close();
    }
}

