import java.util.Scanner;
public class programa_par {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca un numero ");
        int numero = sc.nextInt();
        if (numero % 2 == 0) {
            System.out.println("es par");
        } else {
            System.out.println("es impar");
        }
        sc.close();
    }
}