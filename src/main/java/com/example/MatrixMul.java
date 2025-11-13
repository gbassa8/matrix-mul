package com.example;

import java.util.Random;

public abstract class MatrixMul {

    static final int SIZE = 1024;
    static final long SEED = 6834723L;

    protected double[][] A = new double[SIZE][SIZE];
    protected double[][] B = new double[SIZE][SIZE];
    double[][] C = new double[SIZE][SIZE];

    public MatrixMul() {
        generateMatrix();
    }

    public abstract void multiply();

    public void generateMatrix(){
        Random rand = new Random(SEED);
        // Inicializar matrices A y B con valores aleatorios y C con ceros
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                C[i][j] = 0;
                A[i][j] = rand.nextDouble();
                B[i][j] = rand.nextDouble();
            }
        }
    }

    public void testSpeed(int it){
        System.out.println("Número de ejecuciones: " + it);

        double[] times = new double[it];
        for (int i = 0; i < it; i++) {
            long start= System.nanoTime(); 
            this.multiply();
            long end = System.nanoTime();
            times[i] = (end - start) / 1000000000.0; // /100000000.0 para convertir a segundos 
            generateMatrix();
        }

        double avg = calculateAverage(times); 
        double stdDev = calculateStandardDeviation(times, avg);
        System.out.println("Tiempo promedio de ejecución con "+ this.getClass().getSimpleName() +": " + avg + " segundos. Desvío estándar: " + stdDev + " segundos.");
    } 

    public static double calculateAverage(double[] times) {
       double sum = 0.0;
       for (int i = 0; i < times.length; i++) {
            sum += times[i];   
       }  
       return sum / times.length;
    }

    public static double calculateStandardDeviation(double[] times, double avg) {
        double sum = 0.0;
        for (double t : times) {
            sum += Math.pow(t - avg, 2);
        }
        return Math.sqrt(sum / (times.length - 1));
    }
}

