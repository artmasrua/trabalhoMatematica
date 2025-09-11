public class Main {
    public static void main(String[] args) {
        boolean coluna = true;
        boolean linha = false;
        int arr[] = {
                1, 1, 0, 10,
                1, 0, -1, 5,
                0, 1, -1, 3
        };

        Matrix m = new Matrix(3,4,arr);
        Vector v = new Vector(3, arr, coluna);
        LinearAlgebra l = new LinearAlgebra();

        m.printMatriz(m.matriz);
//        v.printVetor(v.vetor);
        System.out.println();
//        m.printMatriz(l.times(2,m.matriz));
//        v.printVetor(l.times(2, v.vetor));
        m.printMatriz(l.gauss(m.matriz));
    }
}