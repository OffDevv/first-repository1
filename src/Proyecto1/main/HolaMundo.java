package Proyecto1.main;

public class HolaMundo {
    public static void main(String[] args) { //esta es una linea
//=======================================================================================================================// 
   












/* Tipos de datos primitivos 


    byte (8 bytes de memoria) = -128 hasta 127
    short (16 bytes de memoria ) = –32,768 a 32,767
    int (32 bytes de memoria ) = –2,147,483,648 a 2,147,483,647 -----> Este es el mas usado por los programadores
    long (64 bytes de memoria) = –9,223,372,036,854,775,808 a 9,223,372,036,854,775,807*/


    //Ejemplo:

    byte entero = 12;
    System.out.println("Numero entero: " + entero + " (Este dato uso el tipo byte)");
    System.out.println(' ');
    int entero1 = 13;
    System.out.println("Numero entero " + entero1 + " (este dato uso el tipo de byte int, es la mas usada)");
    System.out.println(' ');


//  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==

        /*Para las que pueden almacenar datos de tipo decimal existen las variables double y float
        Float (32 bits en memoria): ±3.4e−38 a ±3.4e+38 (con decimales)
        double (64 bits en memoria): ±1.7e−308 a ±1.7e+308 (más preciso)
        */
        System.out.println(' ');
    float decimal = 3.1415f;  //para decirle al programa que quiero que este dato sea de tipo float debo agregarle la f
    System.out.println("El numero en decimal es: " + decimal + " (este uso el formato float)");
    double decimal1 = 443.34534543;
    System.out.println("El segundo numero en decimal es: " + decimal1 + " (Este uso el formato double)");

    //  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==
        //para usar los caracteres tenemos que usar la variable char
        //el 1 es un caracter, asi como los siguentes a, r, T, 1
    
        char caracter = 'a' ;  //para declarar el caracter en java debemos usar las comillas simples ('')
        System.out.println("El caracter que mandaste a escribir será " + caracter + " (uso del char)");

    //  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==  ==
        //Ahora toca el turno de los caracteres de tipo booleano, que como todos saben solo pueden tener dos valores, verdadero o falso
        boolean decision = true;
        System.out.println("La decisión que el consejo decidio fue: " + decision + " (uso del boolean)");


//==============================================================================================================================

/*Ahora veremos uno de los tipo de datos que son los no primitivo:

Los datos primitivos son el int, double, float por poner algunos, y los no primitivos son el integer por ejemplo*/
Integer holax = null;
System.out.println("El dato no primitivo usando integer es " + holax);
//estos datos se le pueden agregar lo que son los metodos, cosa que no sucede con los datos primitivos, esto se puede agregar poniendo un punto al final de la variable, yo por ejemplo si le pongo un punto a la variable null me saldran un buen de metodos disponibles para esta variable

//Ya que ahora hemos visto los datos de tipo no primitivo, vamos a ver los datos de tipo caracter que son muy importante
//(es una variable con un tipo de dato no primitivo d tipo string)
String palabraaaaa = "Hola que tal a todos amigos de youtube, este es mi primer dato de tipo string en java"; //Por que use comillas dobles en lugar de comillas simples? facil por que las comillas simples solo son usadas en datos de tipo caracter
System.out.println(palabraaaaa);
//En cadenas se usan las comillas dobles
//Si yo agarro la va





//=======================================================================================================================
        
        //Como imprimir un hola mundo?...

    System.out.println("Hola Mundo, este viene siendo mi primer programa en JAVA, estoy muy feliz y espero aprender a programar como mi gran idolo programacion ATS");
        //Si quisiera autoacompletar, solo podria poner la palabra sout +tab y me hace el System.out.println("");
        System.out.println(' ');
        System.out.println("Hola hola, este es mi curso de Java");
        
                /*hola
                hola
                */
            /*Tipos de datos que existen dentro de java:
                    Existen los datos de tipo entero, real, caracter y booleano que son los mas conocidos
            */

//=======================================================================================================================



// anteriormente se vio que son las variables, son datos que pueden cambiar a lo largo del tiempo, pero ahora que son las constantes...
//ejemplo
int nunero = 10; //   <---- primero nunero es 10
nunero = 15;     //   <---- ahora nunero es 15
System.out.println(nunero);  //   <---- Ahora este dato va a cambiar segun el espacio en memoria, primero era 10 y luego se borro y paso a ser 15

//para declarar los datos de tipo constantes, se hacen de la siguiente manera: 

final int numer0 = 10;
// numer0 = 11; <--- si yo escribiera eso sin las "//" me estaria marcando un error ya que le dije al programa que la variable numer0 no cambie con el tiempo
//Si solo pusiera int seria un dato variable, al ponerle el final se convierte en un dato constante

System.out.println("Numero que es una constante: "+numer0);


























































                
    }
}
