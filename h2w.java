import java.util.*;
public class h2w {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
       
        System.out.println("Enter the String ");
        String a=sc.nextLine();
        String result=" ";
      
        for(int i=0;i<a.length();i++){
            int count=1;
             
             while(i<a.length()-1&&a.charAt(i)== a.charAt(i+1)){
                count++;
                i++;
             }
             if(count==1){
                result+=a.charAt(i);
             }
             else{
                result+=String.valueOf(count);
             }
        }
        System.out.println(result);
    
    }
}
    

