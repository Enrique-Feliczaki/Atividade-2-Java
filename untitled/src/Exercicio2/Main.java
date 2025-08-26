package Exercicio2;

public class Main{
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println(calc.soma(2, 3));
        System.out.println(calc.soma(2.5, 3.7));
        System.out.println(calc.soma(1, 2, 3));
    }
}

