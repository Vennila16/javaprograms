import java.util.*;
public class summa {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] words=s.split(" ");

       String first=words[0];
       for(int i=0;i<words.length;i++){
        if(words[i].equals(first)){
            for(int j=first.length()-1;j>=0;j--){
                System.out.print(first.charAt(j));
            }
        }
            else{
                System.out.print(" "+words[i]+" ");
            }
        }

    }
}
