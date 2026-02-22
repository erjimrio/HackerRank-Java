package Easy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class JavaLoopsI {
    public static void main(String[] args) throws IOException, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int N;
        boolean valid = true;
        do {
            N = Integer.parseInt(bufferedReader.readLine().trim());
            if (N < 2) {
                System.out.println("Insert a number in this range: 2<= N <= 20");
                valid = false;
            }
            else if (N > 20){
                System.out.println("Insert a number in this range: 2<= N <= 20");
                valid = false;
            }
            else {
                valid = true;
            }
        } while (valid != true);

        bufferedReader.close();
        int mult = 0;
        for (int i = 1; i <=10; i++){
            mult = N * i;
            System.out.println(N + " x " + i + " = " + mult);
        }
    }
}
