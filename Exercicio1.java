package cp02;

import java.util.Scanner;

public class Exercicio1 {
	
	//atributos de classe
	private float[] temp; //declaração do array
	private Scanner input; //declaração do Scanner
	
	
	//construtor
	public Exercicio1(int tamanho) {
		System.out.println("Criando um ARRAY com " + tamanho + "elementos *--*");
		System.out.println("-----------------------------------");
		
		temp = new float[tamanho]; //instanciando o array
	}

	// Método para popular o ARRAY
	public void criarArray() {
		System.out.println("*--* Mapeamento das Temperaturas *--*");
		System.out.println("--------------------------------------");
		
		input = new Scanner(System.in); //instanciando um objeto da classe Scanner
		
		for(int i=0; i<temp.length; i++) {
			System.out.printf("Temperatura[%d]: ", i);
			temp[i] = input.nextFloat();
		}
		/**
		* %d - decimal (int,byte, short...)
		* %s - String
		* %c - char
		* %.1f - float ou double
		* 
	*/
	}
	
	//Retornar o maior e o menor elemento do array
	public float[] obterMaiorMenor(){
		System.out.println("*--* Obtendo o maior e o menor elemento das Temperaturas *---*");
		System.out.println("--------------------------------------");
		
		//criando referências (pegando o primeiro elemento do array)
		float maior = temp[0];
		float menor = temp[0];
		
		//percorrendo o array
		for(int i=0; i<temp.length; i++) {
			if(temp[i] > maior) {
				maior = temp[i];
			}
			if(temp[i] < menor) {
				menor = temp[i];
			}
		}
		
		//criando um array de forma direta
		float[] arrayMM = {maior, menor};
		
		return arrayMM;
	}
	
	//Retornar as temperaturas negativas no período mapeado
	public float [] separarTempNegativas() {
		System.out.println("*--* Separando as Temperaturas NEGATIVAS *---*");
		System.out.println("-----------------------------------------------");
		
		//percorrendo o array de temperaturas
		int cont = 0;
		for(int i=0; i<temp.length; i++) {
			if(temp[i] < 0) {
				cont++;				
			}
		}
		
		//criar o array para receber as temperaturas negativas
		float[] arrayNegativos = new float[cont];
		
		
		int j=0;
		for(int i=0; i<temp.length; i++) {
			if(temp[i] < 0) {
				arrayNegativos[j] = temp[i];	
				j++;
			}
		}
		return arrayNegativos;
		
	}
	
	
	//obtendo a media das temperaturas
	public float obterTempMedia() {
		System.out.println("*--* Separando a Temperaturas MÉDIA do período *---*");
		System.out.println("-----------------------------------------------");
		
		float soma =0;
		for(int i=0; i<temp.length; i++) {
			soma+= temp[i];
		}
		
		float media = soma / temp.length;
		return media;
	}
	
	public void imprimirTudo(float[] arrayMM, float[] tempNegativas, float media) {
		System.out.println("*--* Imprimindo TODOS... *---*");
		System.out.println("-----------------------------------------------");
		System.out.printf("Maior: %.1f \nMenor: %.1f\n", arrayMM[0], arrayMM[1], media);
		
		for(int i=0; i<tempNegativas.length; i++) {
			System.out.println("---- Temperaturas NEGATIVAS -----");
			 System.out.printf("Temperaturas Negativas: %.1f\n", tempNegativas[i]);
		}
	}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
} 