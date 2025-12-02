import java.util.*;
public class day2a {

        public static void main(String[] args) {
         int conf;
            Scanner sc = new Scanner(System.in);
        int t =sc.nextInt();
        
        while(t>0){
            int n = sc.nextInt();
            t--;
           if(n%2!=0){
            conf=0;
           } 
           else{
            conf=(n/4)+1;
           }System.out.println(conf);
        }
    }
}

