import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        boolean coluna = true;
        boolean linha = false;
//        int arr[] = {
//                1, 1, 0, 10,
//                1, 0, -1, 5,
//                0, 1, -1, 3
//        };
//        Exemplo 01 Criar matriz 1 e matriz 2:
//        int arr1[] = {
//                1,2,3,4,5,0,7,8
//        };
//        Matrix m1 = new Matrix(2,2,arr1);
//        System.out.println("Matriz 1: ");
//        m1.printMatriz(m1.matriz);
//        System.out.print("Elemento i=1,  j=2 => ");
//        System.out.println(m1.getElement(1,2));
//        m1.setElement(1,2,9);
//        System.out.println("Matriz 1 apos o set: ");
//        m1.printMatriz(m1.matriz);
//
//        System.out.println();
//
//        Matrix m2 = new Matrix(3,3,arr1);
//        System.out.println("Matriz 2: ");
//        m2.printMatriz(m2.matriz);
//        System.out.print("Elemento i=1, j=2 => ");
//        System.out.println(m2.getElement(2,2));
//        m2.setElement(2,3,4);
//        System.out.println("Matriz 2 apos o set: ");
//        m2.printMatriz(m2.matriz);
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//
////        Exemplo 02 Criar um vetor do tipo linha e tipo coluna.
//        int arr2[] = {1,2,3,4};
//        Vector vC = new Vector(4, arr2, coluna);
//        System.out.println("Vetor coluna: ");
//        vC.printVetor(vC.vetor);
//        System.out.print("Elemento i=2 => ");
//        System.out.println(vC.getElement(2, coluna));
//        vC.setElement(1, 7, coluna);
//        System.out.println("Vetor coluna apos o set: ");
//        vC.printVetor(vC.vetor);
//
//        System.out.println();
//
//        Vector vL = new Vector(3, arr2, linha);
//        System.out.println("Vetor linha: ");
//        vL.printVetor(vL.vetor);
//        System.out.print("Elemento i=3 => ");
//        System.out.println(vL.getElement(3, linha));
//        vL.setElement(2, 5, linha);
//        System.out.println("Vetor linha apos o set: ");
//        vL.printVetor(vL.vetor);
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//
////        Exemplo 03: Usar o metodo  transpose para matriz e vetor
        LinearAlgebra l = new LinearAlgebra();
//
//        System.out.println("Matriz 2: ");
//        m2.printMatriz(m2.matriz);
//        System.out.println("Matriz 2 transposta: ");
//        m2.printMatriz(l.transpose(m2.matriz));
//
//        System.out.println();
//        System.out.println("Vetor linha: ");
//        vL.printVetor(vL.vetor);
//        System.out.println("Vetor linha transposto: ");
//        vL.printVetor(l.transpose(vL.vetor));
//
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//
////        Exemplo 04: Usar o metodo sum somar dois vetores ou duas matrizes.
//        System.out.println("Vetor linha: ");
//        vL.printVetor(vL.vetor);
//        System.out.println("Vetor linha += ele mesmo:");
//        vL.printVetor(l.sum(vL.vetor, vL.vetor));
//
//        System.out.println();
//
//        System.out.println("Matriz 1: ");
//        m1.printMatriz(m1.matriz);
//        System.out.println("Matriz 1 += ele mesmo:");
//        m1.printMatriz(l.sum(m1.matriz, m1.matriz));
//
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//
//      Exemplo 05: Produto entre um numero escalar e uma matriz ou vetor. (metodo times)
//        System.out.println("Matriz 2: ");
//        m2.printMatriz(m2.matriz);
//        System.out.println("Numero 2 * Matriz 2");
//        m2.printMatriz(l.times(2, m2.matriz));
//
//        System.out.println();
//
//        System.out.println("Vetor coluna: ");
//        vC.printVetor(vC.vetor);
//        System.out.println("Numero 2 * Vetor coluna");
//        vC.printVetor(l.times(2, vC.vetor));
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();

//      A PARTIR DAQUI TEM QUE COMENTAR DO EXEMPLO 5 ATE O EXEMPLO 1.
//      A PARTIR DO EXEMPLO 6 CADA UM FUNCIONA SOZINHO, por exemplo: descomenta o 7 e comenta 6 e assim vai até o ultimo.

//      Exemplo 06: Produto entre um vetor linha e um vetor coluna. (metodo times) funcionou.
//        int arr5[] = {2,2,2};
//        int arr6[] = {3,3,3};
//
//        Vector vLinha = new Vector(3, arr5, linha);
//        System.out.println("Vetor linha: ");
//        vLinha.printVetor(vLinha.vetor);
//        Vector vColuna = new Vector(3,arr6, coluna);
//        System.out.println("Vetor Coluna: ");
//        vColuna.printVetor(vColuna.vetor);
//        System.out.println();
//        System.out.println("Multiplicacao entre os dois: ");
//        vLinha.printVetor(l.times(vLinha.vetor, vColuna.vetor));

//        Exemplo 07: Produto entre um vetor coluna e um vetor linha. obs: vira uma matriz. (times) funcionou.
//        int arr7[] = {2,3,1};
//        int arr8[] = {1,4,5};
//        Matrix ma = new Matrix(2,2,arr7);
//        Vector vcol = new Vector(3, arr7, coluna);
//        System.out.println("Vetor coluna: ");
//        vcol.printVetor(vcol.vetor);
//        Vector vlin = new Vector(3,arr8, linha);
//        System.out.println("Vetor linha: ");
//        vlin.printVetor(vlin.vetor);
//        System.out.println();
//        System.out.println("Multiplicacao entre os dois: ");
//        ma.printMatriz(l.times(vcol.vetor, vlin.vetor));

//        Exemplo 08: Produto entre vetor linha e matriz. funcionou.
//        int arr9[] = {2,4,5};
//        int arr10[] = {2,7,1,2,6,-7};
//        Vector vL = new Vector(3,arr9,linha);
//        System.out.println("Vetor linha: ");
//        vL.printVetor(vL.vetor);
//        Matrix m = new Matrix(3,2,arr10);
//        System.out.println("Matriz: ");
//        m.printMatriz(m.matriz);
//        System.out.println("Multiplicacao: ");
//        vL.printVetor(l.times(vL.vetor, m.matriz));
//
//        Exemplo 09: Produtor entre duas Matrizes. funcionou.
//        int arr11[] = {5, -3, 1, 0};
//        int arr12[] = {2, 6, -1, 4};
//        Matrix m1 = new Matrix(2,2,arr11);
//        System.out.println("Matriz 1: ");
//        m1.printMatriz(m1.matriz);
//        Matrix m2 = new Matrix(2,2,arr12);
//        System.out.println("Matriz 2: ");
//        m2.printMatriz(m2.matriz);
//        System.out.println("Produto entre as matrizes: ");
//        m1.printMatriz(l.times(m1.matriz, m2.matriz));
//
//        Exemplo 10: Eliminação Gaussiana. não cosegui, mas vou continuar tentando.
//        Sistema:
//        x + y + z = 1
//        4x + 4y + 2z = 2
//        2x + y - z = 0
//        int arr20[] = {
//            2, 3, 1, 5,
//            4, 6, 3, 10,
//            6, 9, 4, 15
//        };
//        Matrix mAmpliada = new Matrix(3,4,arr20);
//        System.out.println("Matriz Ampliada: ");
//        mAmpliada.printMatriz(mAmpliada.matriz);
//        System.out.println("Eliminação Gaussiana");
//        mAmpliada.printMatriz(l.gauss(mAmpliada.matriz));

    }
}