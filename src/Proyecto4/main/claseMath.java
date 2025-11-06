package Proyecto4.main;

public class claseMath {
    public static void main(String[] args) {
        //=======================================
        int num1= 9;
        double raiz = Math.sqrt(num1); //Para hacer la raiz de cualquier numero, siempre tengo que hacerlo en double, por que al intruducirle un numero este siempre me enviara un double como resultado
        
        //========================================
        //Aqui estamos elevando al cuadrado las diferentes cosas que hay en nuestro codigo, el "resultado" al parecer debe estar en double por que asi funciona la clase math
        int base = 5, exponente = 2;
        double resultado = Math.pow(base,exponente);

        //========================================
        //Metodo para redondear un numero es el siguiente 
        double numero = 4.56; // ---> si quiero redondear un double necesito pasarlo a long
        long resultado1= Math.round(numero);
        
        

        //======================================
        // Metodo para obtener un numero completamente aleatorio:
        double numero2= Math.random();
        
        
        
        
        
        System.out.println("Ejemplo de convertir "+ num1 + " a raiz: " + raiz);
        System.out.println("Ejemplo de elevar " +base+ " a la " + exponente + " potencia es: " + resultado);
        System.out.println("Ejemplo de redondear "+ numero+ " al numero mas proximo es: "+ resultado1);
        System.out.println("Un numero completamente aleatorio es: "+ numero2);
    }
}
