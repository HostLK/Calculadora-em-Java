package projeto1;
import java.util.Scanner;

public class teste {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char sai = ' ';

        while(true){
        System.out.print("\nDigite o seu cálculo: ");
        float num1 = sc.nextFloat();
        String ope = sc.next();
        float num2 = sc.nextFloat();

        switch (ope) {
            case "+":
                System.out.println("Soma: " + (num1 + num2));
                break;
            case "-":
                System.out.println("Subtração: " + (num1 - num2));
                break;
            case "/":
                if(num2 == 0){
                System.out.println("Não é possível dividir por 0.");
                continue;
            } else{
                System.out.println("Divisão: " + (num1 / num2));
            break;
            }
            case "*":
                System.out.println("Multiplicação: " + (num1 * num2));
                break;
            default:
                System.out.println("Cálculo com caracter inválido.");
                continue;
        }

        while(true){
        System.out.print("\nPressione X caso queira sair ou O para continuar: ");
        sai = sc.next().charAt(0);

        if(sai == 'X'){
            System.out.println("Saindo...");
        return;
        } else if(sai == 'O'){
            System.out.println("Continuando...");
        break;
        } else if(sai != 'O' && sai != 'X'){
            System.out.println("Carácter inválido.");
        continue;
        }
            }
        }
    }
}   
