import java.util.Scanner;
public class Media {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		double nota1, nota2, media;
		System.out.println("=== Sistema de Cálculo de Média ===");
		int opcao = 1;
		while (opcao == 1) {
		System.out.print("Digite sua primeira nota: ");
		while (!sc.hasNextDouble()) {
			System.out.print("Entrada Inválida! Digite um número!");
			sc.next();
		}
		nota1 = sc.nextDouble();
		while (nota1 < 0 || nota1 > 10) {
			System.out.print("Sua nota está INVÁLIDA! Digite novamente");
			nota1 = sc.nextDouble();
		}
		System.out.print("Digite sua segunda nota: ");
		while (!sc.hasNextDouble()) {
			System.out.print("Entrada Inválida! Digite um número!");
			sc.next();
		}
		nota2 = sc.nextDouble();
		while (nota2 < 0 || nota2 > 10) {
			System.out.print("Sua nota está INVÁLIDA! Digite novamente");
			nota2 = sc.nextDouble();
		}
		media= (nota1+nota2)/2;
		if (media >=7) {
			System.out.println("--------------------------------------------");
			System.out.println("Sua nota é: " +media + " Você passou de ano.");
			System.out.println("--------------------------------------------");
		}
	 else if (media >=5) {
		 System.out.println("--------------------------------------------");
			System.out.println("Sua nota é: " +media + " Você está de recuperação");
			System.out.println("--------------------------------------------");
		}
		
		
	else {
		System.out.println("--------------------------------------------");
			System.out.println("Sua nota é: " +media + " Você reprovou de ano");
			System.out.println("--------------------------------------------");
	}
		System.out.println("Deseja repetir? (1 = sim / 0 = não):");
		while (!sc.hasNextInt()) {
			System.out.print("Entrada Inválida Digite 1 ou 0: ");
			sc.next();
		}
		opcao = sc.nextInt();
		while (opcao != 0 && opcao !=1) {
			System.out.print("Opção Inválida! Digite 1 (sim) / 0 (não)");
			opcao = sc.nextInt();
		}
		}
		System.out.println("Fim.");
		sc.close();
	}

}
