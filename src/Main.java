import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("1-Soma \n2-Subtração \n3-Multiplicação \n4-Divisão \n5-Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(sc.nextLine());
            if (opcao == 1){
                Soma s = new Soma();
                System.out.println("Valor 1: ");
                int a = Integer.parseInt(sc.nextLine());
                System.out.println("Valor 2: ");
                int b = Integer.parseInt(sc.nextLine());
                System.out.println("A soma dos valores é igual: " + s.calcula(a,b));
            }
            else if (opcao == 2){
                Subtracao subtracao = new Subtracao();
                System.out.println("Valor 1: ");
                int a = Integer.parseInt(sc.nextLine());
                System.out.println("Valor 2: ");
                int b = Integer.parseInt(sc.nextLine());
                System.out.println("A subtração dos valores é igual: " + subtracao.calcula(a,b));
            } else if (opcao == 3) {
                Multiplicacao m = new Multiplicacao();
                System.out.println("Valor 1: ");
                int a = Integer.parseInt(sc.nextLine());
                System.out.println("Valor 2: ");
                int b = Integer.parseInt(sc.nextLine());
                System.out.println("A multiplicação dos valores é igual: " + m.calcula(a,b));
            }
            else if (opcao == 4){
                Divisao d = new Divisao();
                System.out.println("Valor 1: ");
                int a = Integer.parseInt(sc.nextLine());
                System.out.println("Valor 2: ");
                int b = Integer.parseInt(sc.nextLine());
                System.out.println("A divisão dos valores é igual: " + d.calcula(a,b));
            }
            else if (opcao == 5){
                System.out.println("Encerrando...");
                break;
            }
            else {
                System.out.println("Opção inválida");
            }
        }
    }
}