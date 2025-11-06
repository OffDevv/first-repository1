package Ej1.Condicionales;

import javax.swing.JOptionPane;

public class EjercicioMultiploDe10 {
public static void main(String[] args) {
        // float numero;
        // numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero y le diremos si es multiplo de 10"));
        // if (numero%10 == 0){
        // JOptionPane.showMessageDialog(null, "Efectivamente tu numero es multiplo de 10");
        // }else{
        // JOptionPane.showMessageDialog(null, "Tu numero no es multiplo de 10");
        // }
//=======================================================================================================================




// //Pedir dos numeros y decidir cual de los dos es mayor o si son iguales:
// float num1, num2, numEntrada;
// num1 =Float.parseFloat(JOptionPane.showInputDialog("Digite el primer numero para que los comparemos"));
// num2 =Float.parseFloat(JOptionPane.showInputDialog("Digite el segundo numero para que los comparemos"));


// if (num1 > num2){
//     JOptionPane.showMessageDialog(null, "Tu numero "+ num1+ " es mayor que "+num2);
// }else if(num1<num2){
//         JOptionPane.showMessageDialog(null, "Tu numero "+ num2+ " es mayor que "+num1);
//     }else{
//     JOptionPane.showMessageDialog(null, "Ambos numeros son iguales xd");
// }

//=============================================================================================================


// char letra, letraMayus;
// letra = JOptionPane.showInputDialog("Digite un letra cualquiera y le dire si esta es se trata de una mayuscula o una minuscula: ").charAt(0);
// letraMayus = Character.toUpperCase(letra);
// //en el if pude haber usado un Character.isUpperCase(letra);, esta parte de codigo le esta devolviendo un true o un false, y mas el if, este se hubiera estando comparando
// if (letra == letraMayus){
//     JOptionPane.showMessageDialog(null, "Tu letra efectivamente es una mayuscula amigo mio");
//     }else{
//         JOptionPane.showMessageDialog(null, "Tu letra no es una mayuscula");
//     }


//===============================================================================================================


//Programa que calculara el salario de un obrero 
float horasTrabajadas, horasQuitadas, horasExtras; 
horasTrabajadas = Float.parseFloat(JOptionPane.showInputDialog("Digite las horas trabajadas a lo largo de la semana"));
if (horasTrabajadas < 40){
    JOptionPane.showMessageDialog(null, "Usted gano un total de $" + horasTrabajadas*16);
}else if(horasTrabajadas>=40){
    horasQuitadas = horasTrabajadas - 40;
    horasExtras = 640 + (horasQuitadas * 20);
    JOptionPane.showMessageDialog(null, "Usted gano un total de $" +horasExtras);
} 
}
}

