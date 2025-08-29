import java.util.Scanner;
import java.util.ArrayList;


        class Produto {
		
		private String nomeProduto;
		private double preco;
		
		public Produto (String nomeProduto, double preco) {
		this.nomeProduto = nomeProduto;
		this.preco = preco;
		
		}
		public String getNomeProduto()
		{return nomeProduto;}
		
		public Double getPreco() 
		{return preco;}
        }

     class NomeDaClasse {
	
	
	
    public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);

	  System.out.println("Digite quantos produtos você quer:"); 
	   int NUM_PRODUTOS = entrada.nextInt();

		
	   double total = 0;
	   ArrayList<Produto> produtos = new ArrayList<>();
	   
	   for (int i = 0; i < NUM_PRODUTOS ; i++){

		 
         System.out.println("Digite o nome do produto:");
         String nomeProduto = entrada.next();
		 

		 
		 System.out.println("Digite o preço:");
         double preco = entrada.nextDouble();
		 total = total + preco;
		 
		 
         Produto p = new Produto (nomeProduto, preco);
		 produtos.add(p);
		
	   
	   }
	   
	   System.out.println("Valor total é " + total);
	   
	   for (Produto p : produtos){ 
	   System.out.println("Produto:" + p.getNomeProduto() + ", preço:" + p.getPreco());}

	   
	   }}