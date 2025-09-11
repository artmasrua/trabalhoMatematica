import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

//        int arr[] = {
//                1, 1, 0, 10,
//                1, 0, -1, 5,
//                0, 1, -1, 3
//        };
//        Exemplo 01 Criar matriz 1 e matriz 2:
        int arr1[] = {
                1,2,3,4,5,0,7,8
        };
        Matrix m1 = new Matrix(2,2,arr1);
        System.out.println("Matriz 1: ");
        m1.printMatriz(m1.matriz);
        System.out.print("Elemento i=1,  j=2 => ");
        System.out.println(m1.getElement(1,2));
        m1.setElement(1,2,9);
        System.out.println("Matriz 1 apos o set: ");
        m1.printMatriz(m1.matriz);

        System.out.println();

        Matrix m2 = new Matrix(3,3,arr1);
        System.out.println("Matriz 2: ");
        m2.printMatriz(m2.matriz);
        System.out.print("Elemento i=1, j=2 => ");
        System.out.println(m2.getElement(2,2));
        m2.setElement(2,3,4);
        System.out.println("Matriz 2 apos o set: ");
        m2.printMatriz(m2.matriz);
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

//        Exemplo 02 Criar um vetor do tipo linha e tipo coluna.
        boolean coluna = true;
        boolean linha = false;
        int arr2[] = {1,2,3,4};
        Vector vC = new Vector(4, arr2, coluna);
        System.out.println("Vetor coluna: ");
        vC.printVetor(vC.vetor);
        System.out.print("Elemento i=2 => ");
        System.out.println(vC.getElement(2, coluna));
        vC.setElement(1, 7, coluna);
        System.out.println("Vetor coluna apos o set: ");
        vC.printVetor(vC.vetor);

        System.out.println();

        Vector vL = new Vector(3, arr2, linha);
        System.out.println("Vetor linha: ");
        vL.printVetor(vL.vetor);
        System.out.print("Elemento i=3 => ");
        System.out.println(vL.getElement(3, linha));
        vL.setElement(2, 5, linha);
        System.out.println("Vetor linha apos o set: ");
        vL.printVetor(vL.vetor);
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

//        Exemplo 03: Usar o metodo  transpose para matriz e vetor
        LinearAlgebra l = new LinearAlgebra();

        System.out.println("Matriz 2: ");
        m2.printMatriz(m2.matriz);
        System.out.println("Matriz 2 transposta: ");
        m2.printMatriz(l.transpose(m2.matriz));

        System.out.println();
        System.out.println("Vetor linha: ");
        vL.printVetor(vL.vetor);
        System.out.println("Vetor linha transposto: ");
        vL.printVetor(l.transpose(vL.vetor));

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

//        Exemplo 04: Usar o metodo sum somar dois vetores ou duas matrizes.
        System.out.println("Vetor linha: ");
        vL.printVetor(vL.vetor);
        System.out.println("Vetor linha += ele mesmo:");
        vL.printVetor(l.sum(vL.vetor, vL.vetor));

        System.out.println();

        System.out.println("Matriz 1: ");
        m1.printMatriz(m1.matriz);
        System.out.println("Matriz 1 += ele mesmo:");
        m1.printMatriz(l.sum(m1.matriz, m1.matriz));

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

//      Exemplo 05: Produto entre um numero escalar e uma matriz ou vetor. (metodo times)
        System.out.println("Matriz 2: ");
        m2.printMatriz(m2.matriz);
        System.out.println("Numero 2 * Matriz 2");
        m2.printMatriz(l.times(2, m2.matriz));

        System.out.println();

        System.out.println("Vetor coluna: ");
        vC.printVetor(vC.vetor);
        System.out.println("Numero 2 * Vetor coluna");
        vC.printVetor(l.times(2, vC.vetor));
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

//        Exemplo 06: Produto entre matrizes ou vetores. (metodo dot)
        System.out.println("Vetor linha: ");
        vL.printVetor(vL.vetor);
        System.out.println("Matriz 2: ");
        m2.printMatriz(m2.matriz);
        System.out.println();
        System.out.println("Vetor linha * Matriz 2:");
        m2.printMatriz(l.dot(vL.vetor, m2.matriz));
    }
}