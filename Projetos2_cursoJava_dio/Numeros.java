
Escreva um código onde o usuário informa um número inicial,
 posteriormente irá informar outros N números,
 a execução do código irá continuar até que o número informado 
 dividido pelo primeiro número tenha resto
 diferente de 0 na divisão,
 números menores que o primeiro número 
 devem ser ignorados.
início
    ler numero_inicial

    repetir
        ler numero
        se numero > numero_inicial então
            se numero % numero_inicial = 0 então
                escrever "Número válido:", numero
            senão
                parar repetição
            fim se
        fim se
    até condição de parada
fim
import java.util.Scanner;

public class Numeros {
  public static void main (String[] args){
  
  Scanner scanner = new Scanner(System.in);
  
  System.out.println("Digite um numero:");
  int numeroInicial = scanner.nextInt();  
  
  int numero;
  
  while (true){
   System.out.println("Digite outro numero:");
  numero = scanner.nextInt();  
  
  if (numero < numeroInicial){
  
   System.out.println("numero menor que o numero inicial(digite)");
   
   }
   else if (numero % numeroInicial == 0){
   
   System.out.println("O Número"+ numero +" é válido");
   }
   else {
      System.out.println("Número" + numero + " não é válido");
     break;
}
}
scanner.close();	 
 }
} 
   
   