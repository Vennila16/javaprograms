import java.util.*;
public class exc{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        try {
            int a=sc.nextInt();
            int b=a/0;
        } 
        catch ( ArithmeticException e) {
            System.out.println("arithmetic exception handled");

        }
        catch ( InputMismatchException e) {
            System.out.println("InputMismatch exception handled");

        }
        System.out.println("program ended");
}
}