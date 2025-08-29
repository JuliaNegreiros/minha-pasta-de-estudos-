
import java.util.Scanner;

public class exercicoDiu2 {
    public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);



      System.out.println("Digite os lados do quadrado:");
             double ladosDoQuadrado = scanner.nextDouble(); 

      double areDoQuadrado = ladosDoQuadrado * ladosDoQuadrado;

        System.out.println("A area do quadrado é: " + areDoQuadrado );  
  


        System.out.println("Digite o valor da base do triangulo: ");
        double basedoTriangulo = scanner.nextDouble();

        System.out.println("Digite a altura do triangulo: ");
        double alturaDoTriangulo = scanner.nextDouble();

                double areDoTriangulo = basedoTriangulo * alturaDoTriangulo;
         System.out.println("A area do triangulo é: " + areDoTriangulo );  
                 
         
        

    }    




}