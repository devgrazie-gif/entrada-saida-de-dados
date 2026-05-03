import java.lang.invoke.StringConcatFactory;
import java.util.Scanner;

public class BoasVindas {

   public static void main(String[] args) {

       Scanner scanner = new Scanner(System.in);

       System.out.println("Seja bem-vindo ao exercício! :)");

       System.out.println("Digite o seu nome completo:");
       String nome = scanner.nextLine();

       System.out.println("Agora digite seu CPF:");
        String CPF = scanner.nextLine();

        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();

        System.out.println("Digite seu peso:");
        double peso = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Agora digite sua altura:");
        double altura = scanner.nextDouble();

        System.out.println("Por último, digite seu estado civil:");
        String estadoCivil = scanner.nextLine();



        scanner.close();

        System.out.println("O seu nome é " + nome + ", o seu CPF é " + CPF + ", a sua idade é " + idade + " anos, o seu peso é " + peso + "kg, a sua altura é " + altura + "cm e seu estado civil é " + estadoCivil + "." );


   }
}
