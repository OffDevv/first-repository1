package Proyecto6.main;

import javax.swing.JOptionPane;

public class Condicional_switch {
public static void main(String[] args) {
    
    /*El dia de hoy veremos la condicional switch en java, se define de la siguiente manera:
    
    switch(dato){
    case 1: Instrucciones1;
            break;
    case 2: Instrucciones1;
            break;
    ...
    case n: Instrucciones1;
            break;
    default : casoContrario;
            break;
    }
    
     */

int dato;
dato = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero entre el 1 y el 5")); //lo hago de esta manera para convertir el string a tipo int
switch (dato) {
    case 1: JOptionPane.showMessageDialog(null, "Este numero es el uno"); //Aqui ya no hace falta ponerle el integer al OptionPane
        break;
    case 2: JOptionPane.showMessageDialog(null, "Este numero es el dos");
        break;
    case 3: JOptionPane.showMessageDialog(null, "Este numero es el tres");
        break;
    case 4: JOptionPane.showMessageDialog(null, "Este numero es el cuatro");
        break;
    case 5: JOptionPane.showMessageDialog(null, "Este numero es el cinco");
        break;
    default: JOptionPane.showMessageDialog(null, "Es un pendejo, ni hizo cas y escribio otra mamada");
        break;
    
}
}
}
