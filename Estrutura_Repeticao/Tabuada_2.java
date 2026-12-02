import java.util.Scanner;
public class Tabuada_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero = ");
        int numero = sc.nextInt();

        int impares = 0;
        int pares = 0;

        for (int i = 1; i <=10 ; i++) {

            int r = numero * i;

            if (r % 2 == 0){
                pares++;
            }else {
                impares++;
            }

            System.out.println(numero + " x " + i + " = " + r);

        }

        System.out.print("A quantidade de numeros pares é = " + pares + " A quantidade de numeros impares é = " + impares);
    }


}
