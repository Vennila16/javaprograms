import java.util.*;
public class ASEC {
    public static void main(String aargs[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int temp[]=new int[n*n];
        int idx=0;
         for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                temp[idx++]=arr[i][j];
            }
        }
        for(int i=0;i<temp.length-1;i++){
            for(int j=0;j<temp.length-1-i;j++){
                if(temp[j]>temp[j+1]){
                    int t=temp[j];
                    temp[j]=temp[j+1];
                    temp[j+1]=t;
                }
            }
        }
         idx=0;
         for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=temp[idx++];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();
        }
    }
}

// }
// import java.util.*;
// public class ASEC{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//         for(int i=0;i<n;i++){
            
//                 arr[i]=sc.nextInt();
//            // System.out.print(arr[i]+" ");
//         }
//        // Arrays.sort(arr);
//         //System.out.println();
//         for(int i=0;i<n-1;i++){
//             for(int j=0;j<n-1-i;j++){
//                 if(arr[j]>arr[j+1]){
//                     int t=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=t;
//                 }
//             }
//         }
//             for(int i=0;i<n;i++){
            
//                 //arr[i]=sc.nextInt();
//             System.out.print(arr[i]+" ");
//         }    
            
//         }
//     }

        

