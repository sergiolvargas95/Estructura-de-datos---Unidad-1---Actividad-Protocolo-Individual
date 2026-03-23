package com.registro_llamadas;


public class Main {
    public static void main(String[] args) {    
        int[] llamadasTelefonicas = {5, 12, 3, 27, 8, 15, 20, 2, 10, 18};

        System.out.println("========== Registro de llamadas telefónicas: ==========");

        imprimirLlamadas(llamadasTelefonicas);
        calcularTotalMinutos(llamadasTelefonicas);
        identificarLlamadaMasLarga(llamadasTelefonicas);
    }

    /**
     * 1. Imprimir arreglo de llamadas
     */
    public static void imprimirLlamadas(int[] llamadas) {
        System.out.println("Duración de cada llamada: ");
        System.out.println("------------------------------");

        for(int i = 0; i < llamadas.length; i++) {
            System.out.println("Llamada " + (i + 1) + ": " + llamadas[i] + " minutos.");
        }
    }

    /**
     * 2. Calcular duración total de llamadas
     */
    public static void calcularTotalMinutos(int[] llamadas) {
        int totalMinutos = 0;

        for(int llamada: llamadas) {
            totalMinutos += llamada;
        }
        System.out.println("========== TOTAL DE MINUTOS USADOS ==========");
        System.out.println("Total de minutos usados: " + totalMinutos + " minutos");
    }

    /**
     * 3. Identificar la llamada más larga
     */
    public static void identificarLlamadaMasLarga(int[] llamadas) {
        int duracionMaxima = llamadas[0];
        int indiceLlamadaMasLarga = 0;

        for(int i = 1; i < llamadas.length; i++) {
            if(llamadas[i] > duracionMaxima) {
                duracionMaxima = llamadas[i];
                indiceLlamadaMasLarga = i;
            }
        }
        System.out.println("========== LLAMADA MÁS LARGA ==========");
        System.out.println("Llamada " + (indiceLlamadaMasLarga + 1) + " con una duración de " + duracionMaxima + " minutos");
    }
}