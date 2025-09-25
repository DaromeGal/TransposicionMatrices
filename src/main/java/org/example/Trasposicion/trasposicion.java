package org.example.Trasposicion;


import org.example.Trasposicion.util;

import static org.example.Trasposicion.util.print2DArray;
import static org.example.Trasposicion.util.transposeMatrix;

public class trasposicion {

    public static void main(String[] args) {
        int[][] A = util.fillFromKeyboard(3, 3);
        System.out.println("La matriz A introducida es: ");
        util.print2DArray(A);
        System.out.println("La transpuesta de la matriz introducida es: ");
        util.print2DArray(transposeMatrix(A));
        System.out.println("La matriz A es cuadrada???: "+util.isSquareMatrix(A));
        System.out.println("La matriz A es simetrica???: "+util.esSimetrica(A));



    }
}
