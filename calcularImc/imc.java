import java.util.Scanner;

public class imc {

    public static void main(String[] args) {

        double altura, peso, calculoimc;

        Scanner ler = new Scanner(System.in);

        System.out.println("Digite a sua altura:");
        altura = ler.nextDouble();

        System.out.println("Digite o seu peso:");
        peso = ler.nextDouble();

        calculoimc = peso / (altura * altura);

        System.out.printf("Seu valor do imc é igual a: %.1f%n", calculoimc);

        if(calculoimc < 18.5) {
            System.out.println("Você está abaixo do peso");
        }

        else if(calculoimc >= 18.5 && calculoimc < 25) {
            System.out.println("Você está com o peso normal");
        }

        else if(calculoimc >= 25 && calculoimc < 30) {
            System.out.println("Você está com sobrepeso");
        }

        else {
            System.out.println("Você está com obesidade");
        }

        ler.close();
    }

}