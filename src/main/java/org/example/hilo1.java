package org.example;

public class hilo1 extends Thread{@Override

public void run(){
    for (int i = 0; i<= 5; i ++){
        System.out.println("G");

        try {
            hilo1.sleep(1000);
        }catch (InterruptedException e){
            System.out.println("Error en la clase del hilo 1" + e);
        }

    }
}


}
