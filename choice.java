import java.util.*;
public class choice{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print("Enter a choice: ");
        char ch=sc.next().charAt(0);
        switch(ch){
            case '+':
                {
                System.out.println(a+b);
                break;
                }
                case '-':
                    {
                System.out.println(a-b);
                break;
                    }
                case '*':{
                System.out.println(a*b);
                break;}
                case '/':{
                System.out.println(a/b);
                break;}
                case '%':{
                System.out.println(a%b);
                break;}
        }
    }



}
