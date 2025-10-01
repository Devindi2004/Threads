package org.example;

import java.util.concurrent.SynchronousQueue;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Calculation calculation = new Calculation();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                calculation.increment();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                calculation.increment();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(calculation.num);
    }
}

class Calculation{
    int num;
    public synchronized void increment(){
        num++;
    }

    //race condition - unpredictable result
    //data inconsistency - wrong result
    //deadlock - infinite loop (ex: T1 is waiting for T2 and T2 is waiting for T1)

}