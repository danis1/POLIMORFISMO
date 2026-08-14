package br.edu.fatecpg.SistemaConversor.model;

public class Conversor {

    // Celsius -Fahrenheit
    public void converter(double celsius) {
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
    }

    // Quilômetros - milhas
    public void converter(int km) {
        double milhas = km * 0.621371;
        System.out.println(km + "km = " + milhas + " milhas");
    }

    // String - maiúsculas
    public void converter(String texto) {
        System.out.println(texto.toUpperCase());
    }
}