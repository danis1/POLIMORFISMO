package br.edu.fatecpg.SistemaCalculadora.view;
import java.util.Scanner;

import br.edu.fatecpg.SistemaCalculadora.model.Calculadora;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		System.out.print("======= Calculadora ========\n\n");
		
		
		//passando a b c
		Calculadora c1 = new Calculadora(10,20,30,40.0,50.0);
		c1.somar();
		c1.somar(10,20,30);


		//passando double
		Scanner scan = new Scanner(System.in);

		System.out.print("=======Passando Outros parâmetros para Calculadora========\n\n");

		System.out.print("Digite o primeiro número com decimal (Exemplo 10.20)\n");
		double x = scan.nextDouble();

		System.out.print("Digite o segundo número com decimal (Exemplo 10.20)\n");
		double y = scan.nextDouble();

		c1.somar(x, y);

scan.close();


	}
}
