public class Matrix {
    private int rows;
    private int cols;
    private double[][] elements;


    public Matrix(int rows, int cols, double[] elementsArray) {

        this.rows = rows;
        this.cols = cols;
        this.elements = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.elements[i][j] = elementsArray[i * cols + j];
            }
        }

    }

    public double get(int i, int j){
        return elements[i-1][j-1];
    }

    public void set(int i, int j, double valor){
        elements[i-1][j-1] = valor;
    }

    public boolean Square(){
        if (rows == cols) {
           return true;
        } else {
            return false;
        }
    }

    public int getCols() {
        return cols;
    }

    public int getRows() {
        return rows;
    }

    public void printMatrix(){
        for (int i = 0; i < rows ; i++) {
            System.out.print("[ ");
            for (int j = 0; j < cols; j++) {
                System.out.print(elements[i][j] + " ");
            }
            System.out.println("]");
        }
    }


}
