import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        int[][] matrix = new int[10][10];
Scanner input = new Scanner(System.in);
        System.out.println("Enter " + matrix.length + " rows and " +
                matrix[0].length + " columns: ");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] =  (int) (Math.random() * 100);
            }

        }
        for( int i = 0 ; i<matrix.length;i++){
            for(int j=0 ; j<matrix[i].length;j++){
                System.out.println(matrix[i][j]);
            }

        }
    }
}
