package br.edu.fatecpg.SistemaConversor.view;
import br.edu.fatecpg.SistemaConversor.model.Conversor;

public class Main {

    public static void main(String[] args) {

        Conversor c1 = new Conversor();

        c1.converter(100.0);       
        c1.converter(10);          
        c1.converter("hello");    
    }
}