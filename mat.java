import java.util.*;
public class mat {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int arr[][]=new int[a][a];
        for(int i=0;i<a;i++){
            for(int j=0;j<a;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int b=sc.nextInt();
        int ar[][]=new int[b][b];
        for(int i=0;i<b;i++){
            for(int j=0;j<b;j++){
                ar[i][j]=sc.nextInt();
            }
        }
        if(a!=b){
            System.out.println("matrix multipliction is invalid");
            return;
        }
        int c[][]=new int[a][a];
        for(int i=0;i<a;i++){
            for(int j=0;j<a;j++){
                int sum=0;
                for(int k=0;k<a;k++){
                    sum+=arr[i][k]*ar[k][j];
                }
                c[i][j]=sum;
            }
        }
        for(int i=0;i<a;i++){
            for(int j=0;j<a;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }

    }
}
