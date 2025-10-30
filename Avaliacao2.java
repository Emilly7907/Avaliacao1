package Avaliacao2;

import java.util.Scanner;

public class Avaliacao2 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        //Entrada da temperatura em celsius

        System.out.print("Digite a temperatura em celsius:");

        double celsius = sc.nextDouble();

        //Conversões

        double fahrenheit = (celsius*9/5)+32;

        double kelvin = celsius+273.15;

        //saida formatada

        System.out.print("\n--Conversão de Temperaturas---");

        System.out.printf("Temperatura em celsius: %.2f°C%n" ,celsius);

        System.out.printf("Temperatura em Fahrenheit:%.2f°F%n" ,fahrenheit);

        System.out.printf("Temperatura em kelvin:%.2fk%n" , kelvin);


        sc.close();
    }
}