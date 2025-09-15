
import java.util.Scanner;

public class Task4e {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean ans = true;

        //---------------write your code BELOW this line only!--------------
        
        int n = scanner.nextInt();
        int counter =0;
        while(ans && counter<5) {
            int a = (int)(Math.random()*(n-3)) + 2; 
            counter++;
            int result=1;
            for(int i=0; i<(n-1); i++) {
                result = (result * (a % n)) % n;
            }
            ans=(result==1);
     
        }

        //---------------write your code ABOVE this line only!--------------

        System.out.println(ans);
		scanner.close();
    }
}