
import java.util.Scanner;


public class Task3b {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int ans = 0;

        //---------------write your code BELOW this line only!--------------
        int n = scanner.nextInt();
        int k = scanner.nextInt();        
        int pow = 1;
        for(int i=30; i>0; i--) {
         	pow=pow*2;
        }
        int powm = pow%k;
        ans=1;
        for(;n>=30;n=n-30) {
        	ans=ans*powm;
        }
        
        for(pow=1;n>0;n--) {
        	pow=pow*2;
        }
        powm=pow%k;
        ans=ans*powm;
        ans=ans%k;

        //---------------write your code ABOVE this line only!--------------

        System.out.println(ans);
		scanner.close();
    }
}