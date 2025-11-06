package Proyecto5.main;

import javax.swing.JOptionPane;

public class Condicional_if_else {
public static void main(String[] args) {
/* La sentencia if se puede desmenuzar en dos:
    if (condicion){
    Instruccion1;
    } 

    else{
    Instruccion2;
    }






    un solo "=" es asignacion
    dos "==" le estoy diciendo que es igualdad
    para decir desigualdad debo usar "!="
                
                [EL LADO QUE APUNTA SIEMPRE ES EL MAS CHICO, POR LO TANTO APUNTA AL MENOR Y EL LADO MAS ABIERTO ES EL QUE APUNTA AL MAYOR]
    
    > este es el operador de mayor que
    < este es el operador de menor que 
    >= este es el de mayor o igual
    <= este es el de menor o igual

*/
int numero, dato = 5;

numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero perra"));

        if (numero == dato){ //if (numero != dato){ 
        JOptionPane.showMessageDialog(null, "El numero es 5");
        //JOptionPane.showMessageDialog(null, "El numero es diferente de 5");
    
        }
        else{
        JOptionPane.showMessageDialog(null, "El numero es diferente de 5");
        //JOptionPane.showMessageDialog(null, "El numero es 5");
        
        }
    }
}