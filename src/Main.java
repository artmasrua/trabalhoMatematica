public class Main {
    public static void main(String[] args) {
        boolean coluna = true;
        boolean linha = false;
        int arr[] = new int[4];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        Matrix m = new Matrix(2,2,arr);
        Vector v = new Vector(3, arr, coluna);
        LinearAlgebra l = new LinearAlgebra();

        m.printMatriz(m.matriz);
//        v.printVetor(v.vetor);
        System.out.println();
        m.printMatriz(l.times(2,m.matriz));
//        v.printVetor(l.times(2, v.vetor));
    }
}