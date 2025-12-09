import java.util.*;

public class thirdlargest {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        int arr[]=new int[s];
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
        int max1=Integer.MIN_VALUE;
         int max2=Integer.MIN_VALUE;
        int max3=Integer.MIN_VALUE;
        for(int x:arr){
            if(x>max1){
                max3=max2;
                max2=max1;
                max1=x;
            }
            else if(x>max2&&x!=max1){
                max3=max2;
                max2=x;
            }
             else if(x>max3&&x!=max1&&x!=max2){
                
                max3=x;
            }
        }

       
     System.out.println(max3);
        }
    }



