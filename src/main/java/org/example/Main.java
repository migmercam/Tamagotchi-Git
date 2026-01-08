package org.example;
import java.util.Scanner;

public class Main {
    private static Scanner lector = new Scanner(System.in);
    public static void main(String[] args) {
        int opcion;

        do{
            opcion=menuPrincipal();
            if (opcion==0) System.out.println("!Adios¡");
        }while(opcion != 0);

    }
//Creamos el metodo para que se muestre el menu principal
    private static int menuPrincipal(){
        int opcion = -1;
        while(opcion < 0 || opcion >4){
            System.out.println("~~MENÚ TAMAGOTCHI~~");
            System.out.println("1. Estado");
            System.out.println("2. Comer");
            System.out.println("3. Jugar");
            System.out.println("4. Dormir");
            System.out.println("0. Salir");
            System.out.println("Selecciona una de las opciones del menú");
if(lector.hasNextInt()){
    opcion= lector.nextInt();
}else {
    lector.next();
}

        }return opcion;
    }

    }


