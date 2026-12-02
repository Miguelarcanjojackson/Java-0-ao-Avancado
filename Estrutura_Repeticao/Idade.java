import java.util.Scanner;
public class Idade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int menor_idade = 0;
        int adulto = 0;
        int idoso = 0;


        for (int i = 1; i <=10 ; i++) {

            System.out.print("Digite sua idade = ");
            int idade = sc.nextInt();

            if (idade < 18){

                System.out.println("Menor de idade");

                menor_idade++;
            } else if (idade >=18 && idade <=59) {

                System.out.println("Adulto");
                adulto++;

            } else if (idade > 60) {

                System.out.println("Idoso");
                idoso++;

            }

        }

        System.out.println(menor_idade);
        System.out.println(adulto);
        System.out.println(idoso);
    }
}
