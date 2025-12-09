import java.util.*;
public class insert{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int arr[][]=new int[a][b];
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the elemnet to insert: ");
        int x=sc.nextInt();
        System.out.println("enter the position: ");
        int r=sc.nextInt();
        int c=sc.nextInt();
        if(r<0||r>=a||c<0||c>=b){
            System.out.println("INVALID POS");
            return;
        }
        arr[r][c]=x;
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
        
             System.out.print(arr[i][j]+" ");
        }
    }


       
    }
}
