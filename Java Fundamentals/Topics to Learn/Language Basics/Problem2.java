// Write a program to accepts a String as a command line argument and print a Welcome message as given below.
// CMD: java Problem2.java John
// Output: Welcome John 
public class Problem2 {
    public static void main(String[] args){
        if(args.length!=1){System.out.println("Welcome");return;}
        else{System.out.println("Welcome "+args[0]);}
    }
}
