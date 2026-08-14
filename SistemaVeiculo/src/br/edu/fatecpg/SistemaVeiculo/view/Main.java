package br.edu.fatecpg.SistemaVeiculo.view;
import br.edu.fatecpg.SistemaVeiculo.model.Bicicleta;
import br.edu.fatecpg.SistemaVeiculo.model.Carro;
import br.edu.fatecpg.SistemaVeiculo.model.Veiculo;

public class Main {

	public static void main(String[] args) {
		Veiculo v1 = new Veiculo();
		v1.mover();
		
		Carro c1= new Carro();
		c1.mover();
		
		Bicicleta b1= new Bicicleta();
		b1.mover();

	}

}
