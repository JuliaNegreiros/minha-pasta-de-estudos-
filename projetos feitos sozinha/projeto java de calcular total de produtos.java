import java.util.Scanner;
import java.util.ArrayList;


class NomeDaClasse {
    public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);

	  System.out.println("Digite quantos produtos você quer:"); 
	   int NUM_PRODUTOS = entrada.nextInt();

		
	   double total = 0;
	   ArrayList<String> nomes = new ArrayList<>();
	   
	   for (int i = 0; i < NUM_PRODUTOS ; i++){

         System.out.println("Digite o preço:");
         double preco = entrada.nextDouble();
		 total = total + preco;

       
	
		 
         System.out.println("Digite o nome do produto:");
         String nomeProduto = entrada.next();
		 nomes .add(nomeProduto);
		
	   
	   }
	   
	   System.out.println("Valor total é " + total);
	   for (String nomeProduto :nomes){ 
	   System.out.println("Produto:" + nomeProduto);}

	   
	   }}