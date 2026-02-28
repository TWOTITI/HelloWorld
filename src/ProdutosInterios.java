import java.util.Scanner;

public class ProdutosInterios {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        int n1, n2, n3, multiplicacao;

        System.out.println("Digite o valor de n1: ");
        n1 = leia.nextInt();
        
        System.out.println("Digite o valor de n2: ");
        n2 = leia.nextInt();

        System.out.println("Digite o valor de n3: ");
        n3 = leia.nextInt();
        
        multiplicacao = (n1 * n2 * n3);

        System.out.print("A multiplicação desses números é: "+ multiplicacao);


    }
}
