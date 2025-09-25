package org.example.Trasposicion;

public class util {
    public static int[][] create2DArray(int rows, int cols) {
        return new int[rows][cols];
    }

    // Method to print a 2D array
    public static void print2DArray(int[][] array) {
        for (int[] row : array) {
            for (int elem : row) {
                System.out.print(elem + " ");
            }
            System.out.println();
        }
    }

    public static int[][] fillFromKeyboard(int rows, int cols) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int[][] array = new int[rows][cols];
        System.out.println("Enter elements row by row:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = scanner.nextInt();
            }
        }

        return array;
    }

    public static int[][] sumMatrices(int[][] A, int[][] B) {
        int rows = A.length;
        int cols = A[0].length; //largo de la primera fila
        int[][] C = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                //sumamos elemento a elemento
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        return C;

    }

    public static int[][] restarMatrices(int[][] A, int[][] B) {

        int rows = A.length;
        int cols = A[0].length;
        int[][] C = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                C[i][j] = A[i][j] - B[i][j];
            }
        }
        return C;
    }

    public static int[][] multiplicaMatrices(int[][] A, int[][] B) {
        int filasA = A.length;
        int colsA = A[0].length;
        int filasB = B.length;
        int colsB = B[0].length;

        if (colsA != filasB) {
            throw new IllegalArgumentException("No se pueden multiplicar: columnas de A distinto a filas de B");
        }

        int[][] C = new int[filasA][colsB];

        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }
    public static int[][] transposeMatrix(int[][] A) {
        //condiciones de validez
        int rows = A.length;
        int cols = A[0].length;

        //instanciamos nuevo array

        int[][] transpuesta = new int[rows][cols];
        for (int i=0;i<rows;i++) {
        for (int j=0;j<cols;j++) {
            //cada elemento de A es asignado a su posicion transpuesta
        transpuesta[j][i] = A[i][j];}
        }
        return transpuesta;
    }
    //metodo para comprobar si son iguales
    public static boolean areMatrixEqual(int[][] A, int[][] B) {
        //mismo tamaño
        int rowsA = A.length;
        int colsA = A[0].length;
        int rowsB = B.length;
        int colsB = B[0].length;
        //si distinto tamaño, no son iguales
        if (rowsA != rowsB || colsA != colsB) {
            return false;
        }
        //comprobamos elemento a elemento
        for(int i=0; i<rowsA; i++) {
            for(int j=0; j<colsA; j++) {
                if (A[i][j] != B[i][j]) {
                    return false; // found a dismatch y se pira con false
                }
            }
        }
        return true; //found a dismatch y se pira con false
    }
    //Comprobar si una matriz es cuadrada
    public static boolean isSquareMatrix(int[][] A) {

        int rows= A.length;
        int cols = A[0].length;
        return rows==cols;
    }

    public static boolean esSimetrica(int[][] A){
        if(!isSquareMatrix(A)) {
            return false; //Si no es cuadrada no puede ser simetrica
        }
        // no es simetrica y sale con false
        return  areMatrixEqual(A,transposeMatrix(A)); // es simetrica y sale con true
    }

}
