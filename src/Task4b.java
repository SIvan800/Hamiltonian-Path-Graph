
import java.util.Scanner;

public class Task4b {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int ans = 0;

        //---------------write your code BELOW this line only!--------------
        
        int n = scanner.nextInt();
        for(int m=2; m<=n; m++) {
        	boolean isPrime=true;
        	for(int k=2;(k*k)<=m && isPrime; k++) {
        		if(m!=k && m%k==0) {
        			isPrime=false;
        		}
        	}
        	if(isPrime) {
        		ans++;
        	}
        	else {
        		isPrime=true;
        	}       	
        }
        
        //---------------write your code ABOVE this line only!--------------

        System.out.println(ans);    
		scanner.close();    
    }
}