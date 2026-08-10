import java.util.Scanner;
public class Problem6 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Enter the Gender: ");
        String gender=sc.next();
        System.out.println("Enter the Age: ");
        int age=sc.nextInt();
        if(gender.equals("Male") && age>=1 && age<=58){System.out.println("The percentage of interest is: 8.4%");}
        else if(gender.equals("Male") && age>=59 && age<=100){System.out.println("The percentage of interest is: 10.5%");}
        else if(gender.equals("Female") && age>=1 && age<=58){System.out.println("The percentage of interest is: 8.2%");}
        else if(gender.equals("Female") && age>=59 && age<=100){System.out.println("The percentage of interest is: 9.2%");}
        else{System.out.println("Invalid Input");}
    }
}
