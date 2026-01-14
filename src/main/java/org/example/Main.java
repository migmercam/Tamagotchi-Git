package org.example;

import java.util.Scanner;

public class Main {
    private static Scanner lector = new Scanner(System.in);
    //declaramos las variables de las estadisticas del bicho aqui para usarlas en todo *
    public static int saciedad = 6;
    public static int energia = 6;
    public static int diversion = 6;

    public static void main(String[] args) {
        int opcion;

        do {
            opcion = menuPrincipal();
            if (opcion == 0) System.out.println("!Adios¡");
            if(opcion==1)mostrarEstado();
            else if (opcion==2)comer();


        } while (opcion != 0);

    }

    //Creamos el metodo para que se muestre el menu principal
    private static int menuPrincipal() {
        int opcion = -1;
        while (opcion < 0 || opcion > 4) {
            System.out.println("~~MENU TAMAGOTCHI~~");
            System.out.println("1. Estado");
            System.out.println("2. Comer");
            System.out.println("3. Jugar");
            System.out.println("4. Dormir");
            System.out.println("0. Salir");
            System.out.println("Selecciona una de las opciones del menú");
            if (lector.hasNextInt()) {
                opcion = lector.nextInt();
            } else {
                lector.next();
            }

        }
        return opcion;
    }

    //Creamos el metodo para ver el estado
    private static void mostrarEstado() {
        if (saciedad <= 0 || energia <= 0 || diversion <= 0) {
            System.out.println(" (x_x) Game over!");
            System.out.println(" /|_|\\");
            System.out.println("  | | ");
        }else if (saciedad >= 5 & energia >= 5 & diversion >= 5 ){
            System.out.println(" (•‿•) ¡Estoy feliz!");
            System.out.println(" /|_|\\");
            System.out.println("  | | ");
        }else if (saciedad <= 4 ){
            System.out.println("Hambriento \n" +
                    " (•︵•) ¡ Tengo hambre! \uD83C\uDF57\n" +
                    " /|x|\\\n" +
                    "  | |\n");

        }else if (energia <=4){
            System.out.println("Cansado");
            System.out.println(" (-_-) Zzz");
            System.out.println(" /|_|\\");
            System.out.println("  | | ");

        }else if (diversion <=4){
            System.out.println(" (-︵-) Estoy aburrido");
            System.out.println(" /|_|\\ ¡Juega conmigo!");
            System.out.println("  | | ");

        }
    }
    public static void comer(){
        if(saciedad<10){
        saciedad+=3;
        diversion-=1;
        System.out.println("El tamagotchi ha comido"+"\n saciedad"+saciedad);
    } else {
        System.out.println("No tengo hambre!"+"\n saciedad "+saciedad);
    }
    }
    public static void jugar(){
    if(diversion <= 10){
        diversion +=3;
        if(diversion >10)diversion =10;
        saciedad -=1;
        energia -=1;
        System.out.println("A jugar!  Diversion: "+diversion);
        mostrarEstado();
    }else{
        System.out.println("No quiero jugar más Diversion: "+diversion);
    }
    }
    public static void dormir(){
        if (energia < 10) {
            energia += 3;
            if (energia > 10) energia = 10;
            saciedad -= 3;
            diversion -= 2;
            System.out.println("Zzz... Energía: " + energia);
            mostrarEstado();
        } else {
            System.out.println("¡No tengo sueño!  Energia: "+energia);
        }
    }
    }



