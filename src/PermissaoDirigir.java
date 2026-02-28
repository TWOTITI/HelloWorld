import java.util.Scanner;

public class PermissaoDirigir {
 public static void main(String[] args) {
    Scanner leia = new Scanner(System.in);
    
    

    System.out.print("Digite sua idade: ");
    int idade = leia.nextInt();

         if (idade > 17) {
            System.out.print("Já pode dirigir");
         }else{
                System.out.print("Peça carro ou vá de ônibus!");
         }

    }
}
