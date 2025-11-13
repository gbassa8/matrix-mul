package com.example;

import java.util.concurrent.RecursiveAction;

public class ForkJoinAction extends RecursiveAction{
    private static final int THRESHOLD = 128; // Umbral para la división de tareas
    private double[][] A;
    private double[][] B;
    private double[][] C;
    private int rowStart, rowEnd, colStart, colEnd, size;

    public ForkJoinAction(double[][] A, double[][] B, double[][] C, int rowStart, int rowEnd, int colStart, int colEnd, int size) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.rowStart = rowStart;
        this.rowEnd = rowEnd;
        this.colStart = colStart;
        this.colEnd = colEnd;
        this.size = size;
    }

    @Override
    protected void compute() {
        if (size <= THRESHOLD) 
            // Multiplicación secuencial si el tamaño es menor al umbral
            for (int i = rowStart; i < rowEnd; i++) 
                for (int j = colStart; j < colEnd; j++) 
                    for (int k = 0; k < A[0].length; k++) 
                        C[i][j] += A[i][k] * B[k][j];

        else {
            // Dividir en subtareas si el tamaño es mayor al umbral
            int midRow = (rowStart + rowEnd) / 2;
            int midCol = (colStart + colEnd) / 2;

            ForkJoinAction topLeft = new ForkJoinAction(A, B, C, rowStart, midRow, colStart, midCol, size / 2);
            ForkJoinAction topRight = new ForkJoinAction(A, B, C, rowStart, midRow, midCol, colEnd, size / 2);
            ForkJoinAction bottomLeft = new ForkJoinAction(A, B, C, midRow, rowEnd, colStart, midCol, size / 2);
            ForkJoinAction bottomRight = new ForkJoinAction(A, B, C, midRow, rowEnd, midCol, colEnd, size / 2);

            invokeAll(topLeft, topRight, bottomLeft, bottomRight); // Ejecutar en paralelo
        }
    }
}
