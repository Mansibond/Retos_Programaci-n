/*
 * Reto #1
 * ¿ES UN ANAGRAMA?
 * Fecha publicación enunciado: 03/01/22
 * Fecha publicación resolución: 10/01/22
 * Dificultad: MEDIA
 *
 * Enunciado: Escribe una función que reciba dos palabras (String) y retorne verdadero o falso (Boolean) según sean o no anagramas.
 * Un Anagrama consiste en formar una palabra reordenando TODAS las letras de otra palabra inicial.
 * NO hace falta comprobar que ambas palabras existan.
 * Dos palabras exactamente iguales no son anagrama.
 *
 */

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println(isAnagram("amor", "roma"));
    }

    private static boolean isAnagram(String wordOne, String wordTwo) {
        String lowerWordOne = wordOne.toLowerCase();
        String lowerWordTwo = wordTwo.toLowerCase();

        // Dos palabras exactamente iguales no son anagrama
        if (lowerWordOne.equals(lowerWordTwo)) {
            return false;
        }

        // Convertir a arreglos de caracteres
        char[] arrayOne = lowerWordOne.toCharArray();
        char[] arrayTwo = lowerWordTwo.toCharArray();

        // Ordenar los arreglos
        Arrays.sort(arrayOne);
        Arrays.sort(arrayTwo);

        // Comparar el contenido de los arreglos ordenados
        return Arrays.equals(arrayOne, arrayTwo);
    }
}