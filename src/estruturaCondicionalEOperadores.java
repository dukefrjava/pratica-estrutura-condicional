import java.util.Scanner;

public class estruturaCondicionalEOperadores {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Entre um número: ");
		int numeroUm = scanner.nextInt();
		
		System.out.print("Entre um número: ");
		int numeroDois = scanner.nextInt();
		
		if (numeroUm == numeroDois) System.out.println("Os números são iguais!");
		else if (numeroUm > numeroDois) System.out.println("O maior número é: " + numeroUm);
		else System.out.println("O maior número é: " + numeroDois);
	}
}
