import java.util.Scanner;
public class Aprovacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int aprovados = 0;
        int reprovados = 0;

        for (int i = 1; i <=10 ; i++) {

            System.out.print("Insira a nota aluno " + (i) + " = ");
            double nota = sc.nextDouble();

            if (nota >=7){
                aprovados++;
            }else {
                reprovados++;
            }

        }

        System.out.print("A quantidade de aprovados foi " + aprovados + " E a quantidade de reprovados foi de " + reprovados);
    }
}
