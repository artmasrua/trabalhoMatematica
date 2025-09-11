public class Vector {

    int vetor[][];
    int dim;
    boolean tipo;
    // tipo quando é true, é um vetor coluna,
    // tipo quando é falso é um vetor linha.
    public Vector(int dim, int elements[], boolean tipo) {
        if (tipo) {
            this.vetor = new int[dim][1];
            for (int i = 0; i < dim; i++) {
                vetor[i][0] = elements[i];
            }
        } else {
            this.vetor = new int[1][dim];
            for (int i = 0; i < dim; i++) {
                vetor[0][i] = elements[i];
            }
        }
    }


    public int getElement(int i, boolean tipo) {
        if (tipo == true) {
            return vetor[i-1][0];
        } else {
            return vetor[0][i-1];
        }
    }

    public void setElement(int i, int value, boolean tipo) {
        if (tipo == true) {
            vetor[i-1][0] = value;
        } else {
            vetor[0][i-1] = value;
        }
    }

    public void printVetor(int vetor[][]) {
        if (vetor.length == 1) {
            for (int i = 0; i < vetor[0].length; i++) {
                System.out.print(vetor[0][i] + " ");
            }
            System.out.println();
        } else if (vetor[0].length == 1) {
            for (int i = 0; i < vetor.length; i++) {
                System.out.println(vetor[i][0]);
            }

        }
    }
}
