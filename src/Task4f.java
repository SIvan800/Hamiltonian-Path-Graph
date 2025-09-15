
import java.util.Scanner;

public class Task4f {

    public static void main(String[] args) {
        
		Scanner scanner = new Scanner(System.in);
        int ans = 0;

        //---------------write your code BELOW this line only!--------------

        int x = scanner.nextInt();
        int y = scanner.nextInt();
        boolean found = false;
        int n=0;
        while(!found) {
        	n=(int)(Math.random()*(y-x))+x;
            int counter =0;
            boolean isPrime=true;
            if(n!=2) {
            	while(isPrime && counter<5) {
            		int a = (int)(Math.random()*(n-3)) + 2; 
            		counter++;
            		int result=1;
            		for(int i=0; i<(n-1); i++) {
            			result = (result * (a % n)) % n;
            		}
            		isPrime=(result==1);
            	}
            }
            found=isPrime;
        }
        ans=n;
        
        //---------------write your code ABOVE this line only!--------------

        System.out.println(ans);

		scanner.close();
    }
}