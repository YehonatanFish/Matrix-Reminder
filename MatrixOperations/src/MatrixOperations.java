import java.util.*;
public class MatrixOperations {
    private int[][] matrix;

    private int size;

    public MatrixOperations(int n) {
        this.size = n;
        this.matrix = new int[this.size][this.size];
    }

    public void fillMatrix(){
        Random rand = new Random();
        for(int i=0;i<this.matrix.length;i++) {
            for(int j=0;j<this.matrix[i].length;j++) {
                this.matrix[i][j] = rand.nextInt(1,101); 
            }
        }
    }

    public void printMatrix() {
        for(int i = 0; i < this.matrix.length; i++) {
            for(int j = 0; j < this.matrix[i].length; j++) {
                System.out.print(this.matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void printRowSums(){
        for(int i=0;i<this.matrix.length;i++) {
            int sum = 0;
            for(int j=0;j<this.matrix[i].length;j++) {
                sum += matrix[i][j];
            }
            System.out.println("Sum of row " + i + ": " + sum);
        }
    
    }

    public void printDiagonalSum(){
        int sum=0;
        for(int i=0;i<this.matrix.length;i++){
            sum+=this.matrix[i][i];
        }
        System.out.println(sum);
    }

    public void findMaxElement(){
        int row=0;
        int col=0;
        int max=0;
        for(int i=0;i<this.matrix.length;i++){
            for(int j=0;j<this.matrix[i].length;j++){
                if(this.matrix[i][j]>max){
                     row=i;
                     col=j;
                     max=this.matrix[i][j];

                }
        }
        }
        System.out.println("The max element is "+max+" on row "+row+" on col "+col);

    }


}
