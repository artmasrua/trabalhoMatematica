public class Matrix {

    private byte matriz[][];

    public Matrix(byte rows, byte cols, byte elements[]) {
        byte a = 0;
        for (byte i = 0; i < rows; i++) {
            for (byte j = 0; j < cols; j++) {
                matriz[i][j] = elements[a];
            }
        }
    }

    public byte getElement(byte i, byte j) {
        return matriz[i][j];
    }

    public void setElement(byte i, byte j, byte value) {
        matriz[i][j] = value;
    }

}
