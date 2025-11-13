Este proyecto es un benchmark simple que compara el rendimiento de la multiplicación de matrices utilizando tres implementaciones distintas en Java:

1.  **Secuencial (`SequentialMul`):** Una implementación de un solo hilo con tres bucles anidados. Sirve como base para la comparación.
2.  **ExecutorService (`ExecutorServiceMul`):** Un enfoque paralelo que utiliza un `FixedThreadPool` para asignar el cálculo de cada fila de la matriz resultante a un hilo separado.
3.  **ForkJoinPool (`ForkJoinMul`):** Un enfoque paralelo de divide y conquista que utiliza el framework Fork/Join para dividir recursivamente la tarea de calcular la matriz resultante en sub-tareas.

El proyecto utiliza una clase clase abstracta (`MatrixMul`) que contiene la lógica para generar las matrices y ejecutar las pruebas (`testSpeed`), midiendo el tiempo promedio de ejecución y la desviación estándar sobre múltiples iteraciones.
