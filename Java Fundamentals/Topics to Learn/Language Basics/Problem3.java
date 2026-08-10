// Write a program to accepts two integers as command line arguments and print their sum.
// CMD: java Problem3.java 10 20
// Output: Sum of 10 and 20 is 30
public class Problem3 {
    public static void main(String[] args){
        if(args.length!=2){System.out.println(0);}
        else{System.out.println("The sum of "+args[0]+" and "+args[1]+" is "+(Integer.parseInt(args[0])+Integer.parseInt(args[1])));}
    }
}
