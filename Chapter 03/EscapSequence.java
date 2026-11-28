// package Chapter 03;

public class EscapSequence {
    public static void main(String[] args){

        // Write your code here!

        // There are three type of EscapSequence!:
        // i.single quoted
        // ii.double quoted
        // iii.Triple quoted

        // i.Single quoted!
        String ch = "A";

        // ii. Double quoted!
        String y = "Captain";

        // iii. Triple quoted!
        String message = """
            Who is this pen!
            """;

        System.out.println(ch.equalsIgnoreCase("A"));
        System.out.println("I am escape sequence\"single quoted!\"");

        System.out.println(y.equalsIgnoreCase("Captain"));
        System.out.println("I am EscapSequence\"double quoted!\"");

        System.out.println(message.equalsIgnoreCase("Who is this pen!"));
        System.out.println("I am escapeSequence\"Third quoted!\"");




    }
        
}
