package com.matrices;

public class Main {

    public static void main(String[] args) {

        int[][] numbers = new int[3][3];

        initializeMatrix(numbers);
        printMatrix(numbers);
        traverseByColumns(numbers);
        sumElements(numbers);
        swapFirstAndLastRow(numbers);
        printMatrix(numbers);
    }

    // 1. Inicializar matriz con valores del 1 al 9
    public static void initializeMatrix(int[][] numbers) {
        int value = 1;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] = value++;
            }
        }
    }

    // 2. Imprimir matriz en forma de tabla
    public static void printMatrix(int[][] numbers) {
        System.out.println("=========== MATRIZ ===========");

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.printf("%4d", numbers[i][j]);
            }
            System.out.println();
        }
    }

    // 3. Recorrer matriz por columnas
    public static void traverseByColumns(int[][] numbers) {
        System.out.println("=========== RECORRER POR COLUMNAS ===========");

        for (int j = 0; j < numbers[0].length; j++) {
            for (int i = 0; i < numbers.length; i++) {
                System.out.println(numbers[i][j]);
            }
        }
    }

    // 4. Sumar todos los elementos
    public static void sumElements(int[][] numbers) {
        int suma = 0;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                suma += numbers[i][j];
            }
        }

        System.out.println("=========== SUMA DE ELEMENTOS ===========");
        System.out.println("La suma total es: " + suma);
    }

    // 5. Intercambiar primera fila con la última
    public static void swapFirstAndLastRow(int[][] numbers) {

        int lastRow = numbers.length - 1;

        for (int j = 0; j < numbers[0].length; j++) {
            int temp = numbers[0][j];
            numbers[0][j] = numbers[lastRow][j];
            numbers[lastRow][j] = temp;
        }

        System.out.println("=========== FILAS INTERCAMBIADAS ===========");
    }
}
