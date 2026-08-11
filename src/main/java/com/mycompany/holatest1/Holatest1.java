package com.mycompany.holatest1;

import java.util.Scanner;

public class Holatest1 {  //class clase objeto

    public static void main(String[] args) {  // main funcion principal, todo nuestro codigo empieza por aca
        System.out.println("Hola me llamo eduardo!");//println da un salto
        System.out.print("Hola"); //print se mantiene en la misma linea
        System.out.print("Mundo");
        System.out.println();//sout + tab se autocompleta el println
        
        // tipos de datos
        int entero = 1999;
        float decimal = 4.56f;//float int datos primitivos
        char caracter = 'a';// una comilla en caracter, 2 comillas en cadenas de textos
        boolean desicion = true;
        Integer numero = null;// integer no primitivo, permite almacenar null
        String palabra  = "Hola que tal?";
        final int constante = 10;//final es un dato constante
        
        System.out.println("Entero: "+entero);
        System.out.println("Decimal: "+decimal);
        System.out.println("Caracter: "+caracter);
        System.out.println("Decision: "+desicion);
        System.out.println("No primitivo: "+numero);
        System.out.println("Palabra: "+palabra);
        System.out.println("Constante: "+constante);
        
        //entrada de datos, int, float, double
        
        Scanner entrada = new Scanner(System.in);
        
        int dato;
        System.out.print("Digite un numero: ");
        dato = entrada.nextInt();
        
        System.out.println("El dato es: "+dato);
        
        //entrada de datos tipo cadena
        
        Scanner ingreso = new Scanner(System.in);
        
        String cadena;
        System.out.print("Digite una cadena: ");
        cadena = ingreso.nextLine();//next solo llega hasta el primer espacio, nextline muestra todo
        
        System.out.println("La cadena es: "+cadena);
        
        //entrada de dato tipo caracter
        
        Scanner inicio = new Scanner(System.in);
        
        char letra;
        System.out.print("Digite un caracter: ");
        letra = inicio.next().charAt(0);//next llega hasta el primer espacio y charAT(0) Hasta la primera letra
        
        System.out.println("El caracter es: "+letra);
        
        
        
    }
}
