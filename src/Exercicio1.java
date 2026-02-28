import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        int n1, n2, soma;

        System.out.println("Digite o valor de n1: ");
        n1 = leia.nextInt();
        System.out.println("Digite o valor de n2: ");
        n2 = leia.nextInt();

        soma = (n1+n2);

        System.out.println("A soma é: "+ soma);
        
    }
}
