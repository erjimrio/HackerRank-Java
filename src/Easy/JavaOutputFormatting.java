package Easy;

import java.util.Scanner;

public class JavaOutputFormatting {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("================================");
        for(int i=0;i<3;i++){
            String s1=sc.next();
            int x=sc.nextInt();
            System.out.printf("%-15s%03d%n", s1, x);
            /* %-15s
                    %s → indica que se va a imprimir una cadena.
                    15 → reserva un espacio de 15 caracteres.
                    - → significa que la cadena se alineará a la izquierda dentro de esos 15 espacios.
                %03d
                    %d → indica que se va a imprimir un entero.
                    3 → reserva un espacio de 3 dígitos.
                    0 → rellena con ceros si el número tiene menos dígitos.
                %n
                    Es un salto de línea (igual que \n, pero más seguro porque funciona en cualquier sistema operativo).
             */
        }
        System.out.println("================================");

    }
}
