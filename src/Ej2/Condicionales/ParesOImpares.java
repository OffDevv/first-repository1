package Ej2.Condicionales;

import javax.swing.JOptionPane;

public class ParesOImpares {
    public static void main(String[] args) {
    // int num1, num2;
    //     num1 = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el primer numero"));
    //     num2 = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el segundo numero"));
    //     if (num1%2 == 0 && num2%2==0){
    //         JOptionPane.showMessageDialog(null, "Tanto tu numero "+ num1 + " y "+ num2 +" son pares");
    //     }else if (num1%2 != 0 && num2%2==0){
    //         JOptionPane.showMessageDialog(null, "El numero "+ num1 + " no es par, el "+ num2 +" si es par");
    //     }else if(num1%2 == 0 && num2%2!=0){
    //         JOptionPane.showMessageDialog(null, "El numero "+ num1 + " es par, el "+ num2 +" no lo es");
    //     }else {
    //         JOptionPane.showMessageDialog(null, "Tanto tu numero "+ num1 + " y "+ num2 +" no son pares");

    //     }




    //===================================================================================================================

    //Pedir 3 numeros y ordenarlos de mayor a menor

    float num1, num2, num3;
    num1 = Float.parseFloat(JOptionPane.showInputDialog(null, "ingrese el primer numero"));
    num2 = Float.parseFloat(JOptionPane.showInputDialog(null, "ingrese el segundo numero"));
    num3 = Float.parseFloat(JOptionPane.showInputDialog(null, "ingrese el tercer numero"));
    if ((num1>num2) && (num2>num3)){
        JOptionPane.showMessageDialog(null, "Tus numeros de mayor a menor son: "+ num1 + num2 +num3);
      
            }
        }
    }
