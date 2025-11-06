package Proyecto2.main;

import java.util.Scanner;

public class segundaParte {
    public static void main(String[] args) { // no me tengo que olvidar de escribir el main y luego darle tab para que pueda salir eso y ejecutar mi codigo
        
    
//Ahora si se viene lo bueno papá, aprendere a leer los datos de entrada del usuario en java
//Entrada de datos en JAVA:

    try (Scanner entrada = new Scanner(System.in)){          //Aqui con esto puedo pedirle dos datos al usuario pero necesito la libreria "import java.util.Scanner;", pero se pone sola cuando escribo el segundo escanner en la linea de codigo
    int nuumero;                                       //Estoy declarando una variable numerica entera primitiva, con un valor vacio por asi decirlo.
    System.out.print("Digite un numero porfis: "); //le estoy pidiendo al usuario que meta un numero por consola
    nuumero = entrada.nextInt();                       //
    System.out.println("El numero es: "+ nuumero);}

    //=================================================
    //Entrada con dato tipo decimal
    try (Scanner entrada2 = new Scanner(System.in)){
    float numeroFloat;
    System.out.print("Digite un numero con algun punto decimal: ");
    numeroFloat = entrada2.nextFloat();
    System.out.println("El numero en punto decimal que acabas de agregar es: " + numeroFloat);}

    //=================================================
    //Entrada de tipo dato de cadena
    try (Scanner entrada3 = new Scanner(System.in)){
    String palabra;
    System.out.print("Por favor, escriba una palabra aca: ");
    palabra = entrada3.next();          //Esto lo que hace es guardarme una palabra pero solamente guarda hasta donde exista una linea, si yo escribo "Hola Mundo" y luego devuelvo el texto solo me devolvera "Hola"
    System.out.println("Tu palabra escrita anteriormete fue: "+ palabra);}


    //=================================================
    //Guardando una cadena de palabras dentro de una variable, en este caso la variable Palabra

    try (Scanner entrada4 = new Scanner(System.in)){
    String Palabra;
    System.out.print("Digite una cadena completa: ");
    Palabra = entrada4.nextLine();
    System.out.println("Tu palabra completa fue: " + Palabra);}

    //===============================================
    //Ahora guardaremos un caracter, pero lo haremos con un CharAt(0)
    try (Scanner entradaCaracter = new Scanner(System.in)){
    char letra;
    System.out.print("Digite una palabra y le devolveremos la primera letra: ");
    letra = entradaCaracter.next().charAt(0);
    System.out.println("La primera letra de tu palabra es: " + letra);}

    }
}
