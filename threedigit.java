import java.util.*;
public class threedigit{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int count=0;
        while(n!=0){
            count++;
            //int r=n%10;
            n/=10;
        }
        if(count==3){
            System.out.println(temp+" it is a three digit number");
        }
        else{
            System.out.println(temp+" it is not a three digit number");
        }
    }

}
