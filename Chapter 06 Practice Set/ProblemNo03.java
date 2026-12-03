// package Chapter 06 Practice Set;

public class ProblemNo03 {
    public static void main(String[] args){

        // Write your code here!

        int[][] matrix1 = {{1,2,3},{4,5,6}};

        int[][] matrix2 = {{10,20,30},{40,50,60}};

        int[][] results = {{0,0,0},{0,0,0}};

        for(int i = 0; i < matrix1.length; i++){ // row number of items
            for(int j = 0; j < matrix1[i].length; j++){  // columns numbers of items
                results[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.println(results[i][j] + " ");

            }
        }
            
        

        

    }
    
}
