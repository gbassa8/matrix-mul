package com.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceMul extends MatrixMul {
    
    private int nThreads;
    private ExecutorService executorService;

    public ExecutorServiceMul(int nThreads){
        this.nThreads = nThreads;
    }

    @Override
    public void multiply() {
        this.executorService = Executors.newFixedThreadPool(this.nThreads);
        for (int i = 0; i < SIZE; i++){  
            // las variables que le paso a una función lambda no se tienen que modificar,
            // cosa que no ocurre con i. 
            int row = i;
            executorService.submit(() -> {
                for (int j = 0; j < SIZE; j++) 
                    for (int k = 0; k < SIZE; k++) 
                        C[row][j] += A[row][k] * B[k][j];
            });
        } 
        shutdownExecutor();
        System.out.printf("Fin: %f%n", C[0][0]);
    }

    public void shutdownExecutor(){
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow(); // Fuerzo a que termine. 
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow(); 
        }    
        
    }
}
