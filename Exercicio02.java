package pctEx02;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		int option;
		double preço = 0;
		int quantidade;
		double desconto = 0.9;
		String nomeDoProuto = "";

		System.out.println("MENU PADARIA");
		System.out.println("1- Café (R$4)");
		System.out.println("2- Suco (R$6)");
		System.out.println("3- Sanduíche (R$10)");
		System.out.println("escolha outra opção)");
		option = receba.nextInt();

		System.out.println("digite a quantidade");
		quantidade = receba.nextInt();

		switch(option) {
		case 1:
			preço = 4 * quantidade;
			nomeDoProuto = "Café";
			break;
		case 2:
			preço = 6 * quantidade;
			nomeDoProuto = "Suco";
			break;
		case 3:
			preço = 10 * quantidade;
			nomeDoProuto = "Sanduíche";
			break;
			default :
				System.out.println("opção invalida");
				
				

		}
		System.out.println("O "+nomeDoProuto +" recebeu um desconto de 10%, pois comprou mais de 3 unidades então você pagará: R$ " + preço * desconto);
		receba.close();
		
		
			}

}



	
