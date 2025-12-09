import java.util.*;
public class armstong {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int dul=temp;
        int c=0;
        int a=0;
        while(n!=0){
            c++;
            n/=10;
        }
        while(temp!=0){
            int r=temp%10;
            int p=1;
           for(int i=0;i<c;i++){
            p*=r;
           }
           a+=p;
            temp/=10;
        }
        if(a==dul){
            System.out.println(dul+" it is an amstrong number");
        }
        else{
            System.out.println(dul+" it is not an amstrong number");
        }
    }
}
