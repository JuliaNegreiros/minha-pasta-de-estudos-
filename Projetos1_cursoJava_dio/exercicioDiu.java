import java.util.Scanner;

public class exercicioDiu {
    public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);

       System.out.println("Digite seu nome:");
         String nome = scanner.nextLine();
           System.out.println("Digite o ano do seu nascimento:");
             int idade = scanner.nextInt();
  
                int anoAtual = 2025;
                  int anoNascimento = anoAtual - idade;
    
                    System.out.println("Seu nome é: " + nome);
                    System.out.println(" Sua idade é: " + anoNascimento); 
      
         
           
         
         
         scanner.close();

    }    




}