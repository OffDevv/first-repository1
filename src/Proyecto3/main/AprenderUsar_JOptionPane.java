package Proyecto3.main;

import javax.swing.JOptionPane;

public class AprenderUsar_JOptionPane {
public static void main(String[] args) {
    String cadena;
    int entero;
    char letra;
    double decimal;


    cadena = JOptionPane.showInputDialog("Digite una palabra o cadena de texto: "); //Aqui ocupare usar el JOptionPane.showInputDialog(""); y necesitare la libreria de swing, pero al poner las primeras lineas del JOptionPane, esta libreria se añade automaticamente 
    entero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero entero: "));  //Lo que hace el integer es que todo esto me lo esta guardando como un entero , lo que lo hace mas facil de trabajar
    letra = JOptionPane.showInputDialog("Digite un caracter cualquiera: ").charAt(0);
    decimal = Double.parseDouble(JOptionPane.showInputDialog("Digite un decimal wey: "));


    JOptionPane.showMessageDialog(null, "La cadena es: "+ cadena);
    JOptionPane.showMessageDialog(null, "El numero entero es: "+ entero);
    JOptionPane.showMessageDialog(null, "El caracter es: "+ letra);
    JOptionPane.showMessageDialog(null, "El decimal escrito es: "+ decimal);
}
}
