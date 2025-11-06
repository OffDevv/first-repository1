package ejercicio2.adivinarLaSuma;

import java.util.Scanner;

public class adivinarLaSumaXD {

    public static void main(String[] args) {
        float guillermo,luis,juan, res;
        try (Scanner entrada = new Scanner(System.in)){
        System.out.print("Escribe cuanto tiene guillermo y ps basicamente con eso se haran todas las cuentas xd: ");
        guillermo = entrada.nextFloat();
        luis = (guillermo/2);
        juan = ((guillermo + luis)/2);
        res = guillermo + luis + juan;
        System.out.println("Entre los 3 tienen "+ res);
        }

    }
}
