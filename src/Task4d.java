
import java.util.Scanner;

public class Task4d {

    public static void main(String[] args) {
    	
    	Scanner scanner = new Scanner(System.in);
    	int ans = 0;

        //---------------write your code BELOW this line only!--------------

        int n = scanner.nextInt();
        boolean isComposite = false;
        while(!isComposite) {
            int a = (int)(Math.random()*(n-3)) + 2; 
            ans++;
            int result=1;
            for(int i=0; i<(n-1); i++) {
                result = (result * (a % n)) % n;

            }
            isComposite=(result!=1);
     
        }

        //---------------write your code ABOVE this line only!--------------

        System.out.println(ans);
		scanner.close();
    }
}