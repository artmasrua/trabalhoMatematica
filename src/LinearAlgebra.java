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

        if (a[0].length == b.length && a.length == 1) {
            for (int i = 0; i < b.length; i++) {
                a[0][i] += (a[0][i] * b[i][0]);
            }

        } else if (a[0].length == b.length && a[0].length == 1) {
            for (int i = 0; i < b[0].length; i++) {
                a[i][0] += a[i][0] * b[0][i];
            }

        } else if (a[0].length == b.length && a.length == 1 && b[0].length > 1) {
            for (int i = 0; i < a[0].length; i++) {
                for (int j = 0 ; j < b[0].length; j++) {
                    a[0][i] += a[0][j] * b[i][j];
                }
            }

        } else if (a[0].length == b.length) {
            for (int i = 0; i < b.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    a[i][j] += a[i][j] * b[i][j];
                }
            }
        }
        return a;

    }

    public int[][] dot(int a[][], int b[][]) {

        if (a[0].length == b.length && a.length == 1) {
            for (int i = 0; i < b.length; i++) {
                a[0][i] += (a[0][i] * b[i][0]);
            }

        } else if (a[0].length == b.length && a[0].length == 1) {
            for (int i = 0; i < b[0].length; i++) {
                a[i][0] += a[i][0] * b[0][i];
            }

        } else if (a[0].length == b.length && a.length == 1 && b[0].length > 1) {
            for (int i = 0; i < a[0].length; i++) {
                for (int j = 0 ; j < b[0].length; j++) {
                    a[0][i] += a[0][j] * b[i][j];
                }
            }

        } else if (a[0].length == b.length) {
            for (int i = 0; i < b.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    a[i][j] += a[i][j] * b[i][j];
                }
            }
        }
        return a;
    }

    public int[][] gauss(int a[][]) {
        int rows = a.length;
        int cols = a[0].length;

        int[][] matrizGauss = new int[rows][cols];

        // Copiar a matriz original para evitar modificar a entrada diretamente
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrizGauss[i][j] = a[i][j];
            }
        }

        // Realiza a eliminação gaussiana
        for (int i = 0; i < rows; i++) {
            // Encontra a linha com o maior valor absoluto na coluna i (pivotamento)
            int maiorLinha = i;
            for (int j = i + 1; j < rows; j++) {
                if (Math.abs(matrizGauss[j][i]) > Math.abs(matrizGauss[maiorLinha][i])) {
                    maiorLinha = j;
                }
            }

            // Se o pivô for zero, tentamos fazer o pivotamento para garantir que o pivô não seja zero
            if (matrizGauss[maiorLinha][i] == 0) {
                System.out.println("Matriz singular ou impossível de resolver.");
            }

            // Troca as linhas se necessário
            if (maiorLinha != i) {
                for (int k = 0; k < cols; k++) {
                    int temp = matrizGauss[i][k];
                    matrizGauss[i][k] = matrizGauss[maiorLinha][k];
                    matrizGauss[maiorLinha][k] = temp;
                }
            }

            // Elimina os valores abaixo da diagonal
            for (int j = i + 1; j < rows; j++) {
                // Calcula o fator de multiplicação
                double fator = (double) matrizGauss[j][i] / matrizGauss[i][i];

                // Subtrai a linha atual da linha j para zerar o valor abaixo da diagonal
                for (int k = i; k < cols; k++) {
                    matrizGauss[j][k] = (int) (matrizGauss[j][k] - fator * matrizGauss[i][k]);
                }
            }

            // Agora divide a linha do pivô (linha i) pelo pivô para garantir que o pivô seja 1
            if (matrizGauss[i][i] != 0) {
                int pivot = matrizGauss[i][i];
                for (int k = 0; k < cols; k++) {
                    matrizGauss[i][k] = matrizGauss[i][k] / pivot;
                }
            }
        }

        return matrizGauss;
    }

    public int[][] solve(int a[][]) {
        return gauss(a);
    }
}