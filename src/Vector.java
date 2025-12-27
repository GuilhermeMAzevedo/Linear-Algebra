public class Vector {
    private int dim;
    private double[] elements;

    public Vector(int dim, double[] elements){
        this.dim = dim;
        this.elements = elements.clone();
    }
    
    public double get(int i){
        return elements[i-1];
    }

    public void set(int i, double valor){
        elements[i-1] = valor;
    }

    public int getDim() {
        return dim;
    }

    public double[] getElements() {
        return elements;
    }

    public void printVector(){
        System.out.print("( ");
        for (int i = 0; i < dim; i++) {
            System.out.print(elements[i] + " ");
        }
        System.out.println(")");
    }
}
