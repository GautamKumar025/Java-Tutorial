// package Chapter 05;

public class DoBreakContinue {
    public static void main(String[] args){

        // Write your code here!

        int i = 0;
        do{
            i++;
            if(i == 2){
                System.out.println("Ending the loop :");
                continue;
            }
            System.out.println(i);
            System.out.println("java is a  the great language:");
        }while(i < 5);
        System.out.println("loop ends here :");
    }
}
