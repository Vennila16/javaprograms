import java.util.*;
public class pos{
   public static void main(String args[]){
    Scanner sc=new Scanner(System.in);  
    int a=sc.nextInt();
    int arr[][]=new int[a][a];
    for(int i=0;i<a;i++){
        for(int j=0;j<a;j++){
            arr[i][j]=sc.nextInt();
        }
    }
    System.out.print("Enter the number ");
    int r=sc.nextInt();
    boolean found=false;
    for(int i=0;i<a;i++){
        for(int j=0;j<a;j++){
            if(arr[i][j]==r){
                System.out.print("position is found at "+i+" "+j);
                found=true;
            }
            
        }
    }
    if(!found){
        System.out.println("Element is not found");
    }
}

}
