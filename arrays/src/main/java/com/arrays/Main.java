package com.arrays;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int[] numbers = new int[10];
        int[] oddNumbers = new int[10];
        int[] multipliedNumbers = new int[10];

        Random numberGenerator = new Random();
        Scanner sc = new Scanner(System.in);

        generateNumbers(numbers, numberGenerator);
        printWithFor(numbers);
        printWithForEach(numbers);
        replaceOddNumbers(numbers, oddNumbers);
        multiplyByIndex(numbers, multipliedNumbers);
        linearSearch(numbers, sc);
    }

    // 1. Inicializar arreglo con números aleatorios
    public static void generateNumbers(int[] numbers, Random generator) {
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = generator.nextInt(100) + 1;
        }
    }

    // 2. Recorrer con for clásico
    public static void printWithFor(int[] numbers) {
        System.out.println("============= RECORRIDO FOR =============");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }

    // 2. Recorrer con foreach
    public static void printWithForEach(int[] numbers) {
        System.out.println("============= RECORRIDO FOREACH =============");
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    // 3. Cambiar impares por cero
    public static void replaceOddNumbers(int[] numbers, int[] oddNumbers) {
        System.out.println("============= MODIFICACIÓN VALORES IMPARES POR CERO =============");

        for (int i = 0; i < numbers.length; i++) {
            oddNumbers[i] = numbers[i];

            if (numbers[i] % 2 != 0) {
                oddNumbers[i] = 0;
            }

            System.out.println(oddNumbers[i]);
        }
    }

    // 4. Multiplicar por índice
    public static void multiplyByIndex(int[] numbers, int[] multipliedNumbers) {
        System.out.println("============= MODIFICACIÓN VALORES MULTIPLICADOS POR SU INDICE =============");

        for (int i = 0; i < numbers.length; i++) {
            multipliedNumbers[i] = numbers[i] * i;
            System.out.println(multipliedNumbers[i]);
        }
    }

    // 5. Búsqueda lineal
    public static void linearSearch(int[] numbers, Scanner sc) {
        System.out.println("============= BÚSQUEDA LINEAL =============");
        System.out.println("Ingrese el dato que desea buscar: ");

        int input = sc.nextInt();

        String message = "Valor no encontrado";

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == input) {
                message = "El número " + input + " se encuentra en la posición " + (i + 1);
                break;
            }
        }

        System.out.println(message);
    }
}
