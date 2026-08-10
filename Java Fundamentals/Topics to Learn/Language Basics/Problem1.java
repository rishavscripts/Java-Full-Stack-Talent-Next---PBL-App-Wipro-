// Write a program that accepts two strings as Command line arguments and generate the output int the required format:
// If two Command Line arguments are Wipro and Bangalore then the output generated Should be: Wipro Technologies Bangalore
// CMD: java Problem1.java Wipro Bangalore 
// Output: Wipro Technologies Bangalore

public class Problem1 {
  public static void main(String[] args) {
    if(args.length !=2){System.out.println("Please provide exactly two command line arguments."); return;}
    else{System.out.println(args[0]+" Technologies "+args[1]);}
  }  
}
