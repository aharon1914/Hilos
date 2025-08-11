package org.example;

public class hilo4 extends Thread{
    @Override
    public void run(){
        for (int i = 0; i<= 5; i ++){
            System.out.println("k");

            try {
                hilo4.sleep(1000);
            }catch (InterruptedException e){
                System.out.println("Error en la clase del hilo 4" + e);
            }

        }
    }
}
