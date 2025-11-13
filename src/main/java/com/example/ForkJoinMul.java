package com.example;

import java.util.concurrent.ForkJoinPool;

public class ForkJoinMul extends MatrixMul {

    ForkJoinPool commonPool = ForkJoinPool.commonPool();
    private int nThreads;
    
    public ForkJoinMul(int nThreads){
        this.nThreads = nThreads;
    }

    @Override
    public void multiply() {
        ForkJoinPool pool = new ForkJoinPool(nThreads);
        ForkJoinAction task = new ForkJoinAction(A, B, C, 0, SIZE, 0, SIZE, SIZE);
        pool.invoke(task); 
        pool.shutdown(); 
        System.out.printf("Fin: %f%n", C[0][0]);
    }
}

