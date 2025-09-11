public class Matrix {
    int rows;
    int cols;
    int matriz[][];

    public Matrix(int rows, int cols, int elements[]) {
        int a = 0;
        matriz = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (a == elements.length) {
                    break;
                }
                matriz[i][j] = elements[a];
                a++;
            }
        }
    }

    public int getElement(int i, int j) {
        return matriz[i-1][j-1];
    }

    public void setElement(int i, int j, int value) {
        matriz[i-1][j-1] = value;
    }

    public void printMatriz(int matriz[][]) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}