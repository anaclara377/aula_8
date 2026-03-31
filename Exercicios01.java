package pctEx01;

import java.util.Scanner;

public class Exercicios01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		int option;
		double preço = 0;
		int quantidade;

		System.out.println("MENU PADARIA");
		System.out.println("A- Café (R$4)");
		System.out.println("B- Suco (R$6)");
		System.out.println("C- Sanduíche (R$10)");
		System.out.println("escolha outra opção)");
		option = receba.next().charAt(0);

		System.out.println("digite a quantidade");
		quantidade = receba.nextInt();

		switch(option) {
		case 'a':
			preço = 4 * quantidade;
			break;
		case 'b':
			preço = 6 * quantidade;
			break;
		case 'c':
			preço = 10 * quantidade;
			break;
			default :
				System.out.println("opção invalida");
				
				

		}
		System.out.println("total da compra R$ " + preço);
		receba.close();
			}

}



	
