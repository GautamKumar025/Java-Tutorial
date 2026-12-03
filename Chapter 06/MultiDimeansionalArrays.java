// package Chapter 06;

public class MultiDimeansionalArrays {
    public static void main(String[] args){

        // Write your code here!

        int[][] flats = new int[2][3];  // 2 rows, 3 columns [indxes 0,1,2]

        

        flats[0][0] = 100;
        flats[0][1] = 101;
        flats[0][2] = 102;
        
        // Displaying the Multi-Dimeansional-Array[Using nested for loop]

        System.out.println("Printing 2-D Array Using for loop : ");
        for(int i = 0; i < flats.length; i++){
            for(int j = 0; j < flats[i].length; j++){
                System.out.println(flats[i][j] + " ");
               
            }

            System.out.println(); // Move the next line 
        }

    }
}
    