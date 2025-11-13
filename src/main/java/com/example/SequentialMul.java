package com.example;

public class SequentialMul extends MatrixMul{

    public void multiply() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                for (int k = 0; k < SIZE; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        System.out.printf("Fin: %f%n", C[0][0]);
    }
}
