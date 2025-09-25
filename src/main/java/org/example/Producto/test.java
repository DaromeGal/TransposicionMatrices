package org.example.Producto;

public class test {

    public static void main(String[] args) {

        int[][] A = util.fillFromKeyboard(3,3);
        util.print2DArray(A);

        int[][] B = util.fillFromKeyboard(3,3);
        util.print2DArray(B);

        int[][] C = util.sumMatrices(A,B);
        util.print2DArray(C);

        int[][] D = util.restarMatrices(A,B);
        util.print2DArray(D);


    }

}