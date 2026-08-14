package br.edu.fatecpg.SistemaCalculadora.model;

public class Calculadora {


	public int a, b, c;
	public double x, y;

	public Calculadora(int a, int b, int c, double x, double y) {
		this.a = a;
		this.b = b;
		this.c = c;
		this.x = x;
		this.y = y;
	}
	public void somar() {
		System.out.println("Soma A + B: " + (a+b));
	}

	public void somar(int a, int b, int c) {
		System.out.println("Soma A + B + C: " + (this.a + this.b + this.c)+ "\n");
	}


	public void somar(double x, double y) {
		System.out.println("Soma Double  X + Y: " + (x + y));
	}
}


