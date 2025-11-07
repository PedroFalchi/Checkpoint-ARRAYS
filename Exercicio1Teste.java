package cp02;

public class Exercicio1Teste {

	public static void main(String[] args) {
		
		Exercicio1 exe1 = new Exercicio1(5);
		exe1.criarArray();
		float[] arrayMM = exe1.obterMaiorMenor();
		float media = exe1.obterTempMedia();
		float[] tempNegativas = exe1.separarTempNegativas();
		exe1.imprimirTudo(arrayMM, tempNegativas, media);
		
	}
}
