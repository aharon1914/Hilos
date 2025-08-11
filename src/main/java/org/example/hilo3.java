package org.example;

public class hilo3 extends Thread{

    @Override
    public void run(){
        for (int i = 0; i<= 5; i ++){
            System.out.println("e");

            try {
                hilo3.sleep(1000);
            }catch (InterruptedException e){
                System.out.println("Error en la clase del hilo 3" + e);
            }

        }
    }
}
