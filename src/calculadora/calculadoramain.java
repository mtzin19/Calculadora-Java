package calculadora;
import java.util.Scanner;

public class calculadoramain {
	
	public static void main(String []args) {
		
		// habilita a leitura do usuario
		Scanner scanner = new Scanner(System.in);
		
		// entrada dos valores
		System.out.print("Digite o primeiro numero: ");
		double num01 = scanner.nextDouble(); // converte o valor de entrada em double
		
		System.out.print("Digite o segundo numero: ");
		double num02 = scanner.nextDouble();
		
		// escolha da operação
		System.out.print("Digite a operação ( +, -, *. /): ");
		char operacao = scanner.next().charAt(0); // Essa linha de código é usada para ler um único caractere
		
		double resultado;
		
		// estrutura de decisão
		
		switch (operacao) {
		
		case '+':
			resultado = num01 + num02;
			break;
			
		case '-':
			resultado = num01 - num02;
			break;
			
		case '*':
			resultado = num01 * num02;
			break;
			
		case '/':
			if (num02 != 0) { //se o numero for diferente de zero
				resultado = num01 / num02; // dividir ele
			}else {
				System.out.println("Erro de Divisão por zero"); // se não exibir mensagem de erro
				return;
			}
			break;
			
			
			default: 
				System.out.println("operação invalida!"); // mensagem de erro
				return;
				
			}		
		
				System.out.println("resultado:" +  resultado); //saida de dados
			
			scanner.close();
		
		
	}
	

}
