
import java.util.Random;
import java.util.Scanner;

public class GuessingGame{
 public static void main (String[] args){

 Random random = new Random();
Scanner scanner = new Scanner(System.in);


    int numeroSecreto = random.nextInt(100)+ 1; // Gera um número aleatório entre 1 e 100
    int tentativas = 0;
    boolean acertou = false;
    System.out.println("Bem-vindo ao Jogo de Adivinhação!");
    System.out.println("Tente adivinhar o número secreto entre 1 e 100.");
    

    while (!acertou)
     {
         System.out.println("Digite seu palpite:");
         int numeroDigitado = scanner.nextInt();
         tentativas++; 

        if (numeroDigitado == numeroSecreto){
            System.out.println("Você acertou o número em " + tentativas + " tentativas!");
            acertou = true;
        }
        else if (numeroDigitado < numeroSecreto)
        {
            System.out.println("Muito baixo, tente novamente!");

        }
        else 
        {
            System.out.println("Muito alto, tente novamente!");
        }
    }

        System.out.println("Fim do jogo!");
        scanner.close();

        }
        }
