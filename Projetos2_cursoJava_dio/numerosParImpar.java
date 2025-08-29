Escreva um código que o usuário entre com um primeiro número,
 um segundo número maior que o primeiro e escolha entre
 a opção par e ímpar,
 com isso o código deve informar todos os números pares
 ou ímpares
 (de acordo com a seleção inicial) no intervalo de números
 informados, 
incluindo os números informados e em ordem decrescente

início
    ler numero1
    ler numero2
    ler opcao  // "par" ou "impar"

    para i de numero2 até numero1 passo -1 faça
        se opcao = "par" e i % 2 = 0 então
            escrever i
        senão se opcao = "impar" e i % 2 ≠ 0 então
            escrever i
        fim se
    fim para
fim



import java.util.Scanner;

public class NumerosParImpar{
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
        
		System.out.print("Digite um numero");
		int numero1 = entrada.nextInt();
		
		System.out.print("Digite um numero maior que o outro");
		int numero2 = nextInt();
		
		System.out.print("Digite 1 para pares ou 2 para ímpares: ");
		int opcao = nextInt();
		
		
		for (int i =  numero2; i >= numero1; 1--){
			
		if ( opcao == 1 && i %2 == 0){
			  System.out.println(i + " é par");
		}
		else if (opcao == 2 && i % 2 !=  0 )
			System.out.println(i + "é impar");
		}
	}
	
		
		entrada.close();
}}   

