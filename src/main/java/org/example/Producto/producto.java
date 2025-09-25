package org.example.Producto;

public class producto {

    public static void main(String[] args) {

        int[][] A = util.fillFromKeyboard(3, 3);
        /*
1 2 3
4 5 6
7 8 9

         */
        util.print2DArray(A);
        int[][] B = util.fillFromKeyboard(3, 3);
        /*
9 8 7
6 5 4
3 2 1

         */
        util.print2DArray(B);
        int[][] C = util.multiplicaMatrices(A, B);
        /*
30 24 18
84 69 54
138 114 90

         */
        util.print2DArray(C);


    }
}