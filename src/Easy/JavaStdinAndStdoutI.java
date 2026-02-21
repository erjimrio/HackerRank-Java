package Easy;

import java.util.Scanner;

public class JavaStdinAndStdoutI {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        int myInt1=scanner.nextInt();
        int myInt2=scanner.nextInt();
        int myInt3=scanner.nextInt();

        System.out.println(myInt1);
        System.out.println(myInt2);
        System.out.println(myInt3);
    }
}
