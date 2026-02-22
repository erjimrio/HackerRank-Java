package Easy;

import java.util.Scanner;

public class JavaLoopsII {
    static void main() {
        Scanner in = new Scanner(System.in);
        boolean valid= true;
        int q;
        int a;
        int b;
        int n;
        do {
            q=in.nextInt();
            if(q < 0){
                System.out.println("Insert q number in the range of 0 <= q<= 500");
                valid = false;
            }
            else if(q > 500){
                System.out.println("Insert q number in the range of 0 <= q<= 500");
                valid = false;
            }
            else{
                valid = true;
            }
        } while (valid!=true);

        for(int i=0;i<q;i++){
            do {
                    a = in.nextInt();
                    b = in.nextInt();
                    n = in.nextInt();
                    if (a < 0 || a > 15 || b < 0 || b > 15) {
                        System.out.println("Insert a and b number in the range of 0 <= a,b <= 50");
                        valid = false;
                    }
                    else if (n < 1 || n > 15){
                        System.out.println("Insert n number in the range of 1 <= n <= 15");
                        valid = false;
                    }
                    else{
                        valid = true;
                    }
            } while (valid != true);
            int result = a;
            for (int j = 0 ; j < n; j++) {
                result += Math.pow(2, j) * b;
                System.out.print(result + " ");
            }
            System.out.println();
        }
        in.close();
    }
}
