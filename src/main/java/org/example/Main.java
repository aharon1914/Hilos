package org.example;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello, World!");

        hilo1 hilo1 = new hilo1();
        hilo2 hilo2 = new hilo2();
        hilo3 hilo3 = new hilo3();
        hilo4 hilo4 = new hilo4();

        //hilo1
        hilo1.start();
        try {
            hilo1.sleep(1000);
        }catch (InterruptedException e){
            System.out.println("Error en el Hilo 1" + e);
        }

        //hilo2
        hilo2.start();
        try {
            hilo2.sleep(1000);
        }catch (InterruptedException e){
            System.out.println("Error en el Hilo 2" + e);
        }

        //hilo3
        hilo3.start();
        try {
            hilo3.sleep(1000);
        }catch (InterruptedException e){
            System.out.println("Error en el Hilo 3" + e);
        }

        //hilo4
        hilo4.start();
        try {
            hilo4.sleep(1000);
        }catch (InterruptedException e){
            System.out.println("Error en el Hilo 4" + e);
        }

    }
}