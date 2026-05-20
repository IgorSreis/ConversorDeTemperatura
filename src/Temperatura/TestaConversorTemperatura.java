package Temperatura;

import java.util.Scanner;

public class TestaConversorTemperatura {
    static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        ConversorTemperatura graus = new ConversorTemperatura();

        System.out.println("Informe a temperatura em Celsius:");
        graus.setCelsius(leitor.nextDouble());

        graus.conversaoTotal();
        graus.chamada();
    }
}