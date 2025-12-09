import java.util.*;
class email {
   // Scanner sc=new Scanner(System.in);
    String mail="[a-zA-Z0-9-_+]+@[a-zA-Z]+\\.[a-zA-Z]{2,3}";
}
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
        while(sc.hasNext()){
            String gmail=sc.nextLine();
            if(gmail.matches(new email().mail)){
                System.out.println("Valid");
            }
            else{
                System.out.println("Invalid");
            }
        }
    }
}


