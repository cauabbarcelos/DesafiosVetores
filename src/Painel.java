import entities.Produto;
import java.util.Scanner;

public class Painel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;


        System.out.printf("Digite quantos quartos voce quer: ");
        n = sc.nextInt();

        Produto vect[] = new Produto[10];

        for (int i = 0; i < n; i++) {
            System.out.println("Rent #"+ (i+1)+":");
            System.out.printf("Nome: ");
            String nome = sc.next();
            System.out.printf("Email: ");
            String email = sc.next();
            System.out.printf("Quarto: ");
            int quarto = sc.nextInt();

            vect[quarto] = new Produto( nome ,  email);
        }
        sc.nextLine();
        System.out.println("Quartos escolhidos: ");
        for (int i = 0; i < 10; i++) {
            if (vect[i] != null){
                System.out.println(i + ": " + vect[i]);
            }
        }












        sc.close();
    }
}
