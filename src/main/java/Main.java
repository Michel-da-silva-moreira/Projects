import com.sun.source.tree.WhileLoopTree;

import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){



//        ########################
//        ### desafios feitos ####
//        ###  pelo chat gpt #####
//        ###### BASICOS #########
//        ########################

            // Calculadora simples com terminal

        Scanner sc = new Scanner(System.in);
        System.out.println("Calculadora");
        System.out.println("Digite o primeiro numero: ");
        int num1 = sc.nextInt();
        System.out.println("Digite o segundo numero: ");
        int num2 = sc.nextInt();
        System.out.println("Digite qual operador matematico");
        System.out.println("1: *, 2: +,3: -, 4: /, 5: %");
        int res = sc.nextInt();
        switch(res){
            case 1:
                System.out.println(num1 * num2);
                break;
            case 2:
                System.out.println(num1 + num2);
                break;
            case 3:
                System.out.println(num1 - num2);
                break;
            case 4:
                System.out.println(num1 / num2);
                break;
            case 5:
                System.out.println(num1 % num2);
                break;
        }

            // Conversor de temperatura

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a temperadura em celsius:");
        int celsius = sc.nextInt();
        double fahrenheit =  celsius * 1.8 + 32;
        //double fahrenheit =  (double) (celsius * 9) /5 + 32;
        System.out.println("a conversão de celsius para fahrenheit é: ");
        System.out.println(fahrenheit);



        // verificador de numeros impar e par

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o numero: ");
        int numero = sc.nextInt();


        if (numero % 2 == 0) {
            System.out.println(numero + " é par");
        }else{
            System.out.println(numero +" é impar");
        }

        if (numero >= 0) {
            System.out.println("E é positivo");
        } else {
            System.out.println("E é negativo");
        }


        // Tabuada com terminal
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o numero que deseja a tabuada: ");
        int num1 = sc.nextInt();

        for (int i = 1; i <= 10; i++){
            System.out.println(num1 + " x " + i + " = " + (num1 * i));
        }
    }
}