public class Main {
    public static void main(String[] args) throws Exception {
        MatrixOperations m1=new MatrixOperations(3);
        m1.fillMatrix();
        m1.printMatrix();
        System.out.println();
        m1.printDiagonalSum();
        System.out.println();
        m1.printRowSums();
        System.out.println();
        m1.findMaxElement();
    }
}
