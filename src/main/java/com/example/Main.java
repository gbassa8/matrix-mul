package com.example;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        int it = 15;
        int nThreads = 8;

        MatrixMul mm = new SequentialMul();
        mm.testSpeed(it);
        
        mm = new ForkJoinMul(nThreads);
        mm.testSpeed(it);

        mm = new ExecutorServiceMul(nThreads);
        mm.testSpeed(it);
    }
}

