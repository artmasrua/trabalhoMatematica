import java.lang.classfile.constantpool.ClassEntry;

public class LinearAlgebra {

    public int[][] transpose(int x[][]) {

        if (x.length == 1) {
            int vetorTransposto[][] = new int[x[0].length][1];

            for (int i = 0; i < x[0].length; i++) {
                vetorTransposto[i][0] = x[0][i];
            }
            return vetorTransposto;

        } else if (x[0].length == 1) {
            int vetorTransposto[][] = new int[1][x.length];

            for (int i = 0; i < x.length; i++) {
                vetorTransposto[0][i] = x[i][0];
            }
            return vetorTransposto;

        } else {
            int matrizTransposta[][] = new int[x.length][x[0].length];
            for (int i = 0; i < x.length; i++) {
                for (int j = 0; j < x[i].length; j++) {
                    matrizTransposta[j][i] = x[i][j];
                }
            }
            return matrizTransposta;
        }
    }

    public int[][] sum(int x[][], int y[][]) {

        int n[][] = new int[1][1];

        if (x.length == y.length && x[0].length == y[0].length && x.length == 1) {
            int vetorSomado[][] = new int[1][x[0].length];
            for (int i = 0; i < x[0].length; i++) {
                vetorSomado[0][i] = (x[0][i] + y[0][i]);
            }
            return vetorSomado;

        } else if (x.length == y.length && x[0].length == y[0].length && x[0].length == 1) {
            int vetorSomado[][] = new int[x.length][1];
            for (int i = 0; i < x.length; i++) {
                vetorSomado[i][0] = (x[i][0] + y[i][0]);
            }
            return vetorSomado;

        } else if (x.length == y.length && x[0].length == y[0].length){
            int matrizSomada[][] = new int[x.length][y[0].length];
            for (int i = 0; i < x.length; i++) {
                for (int j = 0; j < y[0].length; j++) {
                    matrizSomada[i][j] = (x[i][j] + y[i][j]);
                }
            }
            return matrizSomada;
        } else {
            System.out.println("Não é posssivel somar as matrizes");
            return n;
        }
    }

    public int[][] times(int a, int b[][]) {

        if (b.length == 1) {
            for (int i = 0; i < b[0].length; i++) {
                b[0][i] *= a;
            }

        } else if (b[0].length == 1) {
            for (int i = 0; i < b.length; i++) {
                b[i][0] *= a;
            }

        } else {
            for (int i = 0; i < b.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    b[i][j] *= a;
                }
            }
        }
        return b;
    }

    public int[][] times(int a[][], int b[][]) { //falta terminar esse aqui
        int n[][] = new int[1][1];
        int matrizProduto[][];
        if (a[0].length == b.length && a[0].length > 1 && b[0].length == 1) {//matriz linha * matriz coluna.
            matrizProduto = new int[1][1];
            for (int i = 0; i < a[0].length; i++) {
                matrizProduto[0][0] += (a[0][i] * b[i][0]);
            }
            return matrizProduto;

        } else if (a[0].length == b.length && a[0].length == 1 && b[0].length > 1) {//matriz coluna * matriz linha. obs: vira uma matriz.
            matrizProduto = new int[a.length][b[0].length];
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    matrizProduto[i][j] += (a[i][0] * b[0][j]);
                }
            }
            return matrizProduto;
        } else if (a[0].length == b.length && a.length == 1){// vetor linha * matriz.
            matrizProduto = new int[1][b[0].length];
            for (int i = 0; i < b[0].length; i++) {
                for (int j = 0; j < b.length; j++) {
                    matrizProduto[0][i] += (a[0][j] * b[j][i]);
                }
            }
            return matrizProduto;

        } else if (a[0].length == b.length) {
            matrizProduto = new int[a.length][b[0].length];
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    for (int x = 0; x < b.length; x++) {
                        matrizProduto[i][j] += (a[i][x] * b[x][j]);
                    }
                }
            }
            return matrizProduto;
        } else {
            System.out.println("Nao é possivel multiplicar:");
        }
        return n;

    }

    public int[][] dot(int a[][], int b[][]) {
        int n[][] = new int[1][1];
        int matrizProduto[][];
        if (a[0].length == b.length && a[0].length > 1 && b[0].length == 1) {//matriz linha * matriz coluna.
            matrizProduto = new int[1][1];
            for (int i = 0; i < a[0].length; i++) {
                matrizProduto[0][0] += (a[0][i] * b[i][0]);
            }
            return matrizProduto;

        } else if (a[0].length == b.length && a[0].length == 1 && b[0].length > 1) {//matriz coluna * matriz linha. obs: vira uma matriz.
            matrizProduto = new int[a.length][b[0].length];
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    matrizProduto[i][j] += (a[i][0] * b[0][j]);
                }
            }
            return matrizProduto;
        } else if (a[0].length == b.length && a.length == 1){// vetor linha * matriz.
            matrizProduto = new int[1][b[0].length];
            for (int i = 0; i < b[0].length; i++) {
                for (int j = 0; j < b.length; j++) {
                    matrizProduto[0][i] += (a[0][j] * b[j][i]);
                }
            }
            return matrizProduto;

        } else if (a[0].length == b.length) {
            matrizProduto = new int[a.length][b[0].length];
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    for (int x = 0; x < b.length; x++) {
                        matrizProduto[i][j] += (a[i][x] * b[x][j]);
                    }
                }
            }
            return matrizProduto;
        } else {
            System.out.println("Nao é possivel multiplicar:");
        }
        return n;
    }

//    public int[][] gauss(int a[][]) { não consegui, mas vou continuar tentando.
//
//    }

//    public int[][] solve(int a[][]) {
//        return gauss(a);
//    }
//}