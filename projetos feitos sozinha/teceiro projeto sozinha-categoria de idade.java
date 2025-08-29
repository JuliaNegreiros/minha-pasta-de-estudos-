 import java.util.Scanner;

public class  Categoria { 

   public static void main (String[] args){

     Scanner entrada = new Scanner (System.in);
     
	 System.out.print ("Digite a sua idade:");
	 int idade = entrada.nextInt();
	 
	 if (idade >= 0 && idade <= 12){
	 System.out.println("Você é uma criança.");}
	 
	 else if (idade >= 13 && idade <= 17 )
	  {
	  System.out.println("Você é um adolescente.");}
	  
	  else if (idade >= 18 && idade <= 59)
	  {
	  System.out.println("Você é um adulto.");}
	  
	 else {
	 System.out.println("Você é um idoso.");}
	 
}}
	  