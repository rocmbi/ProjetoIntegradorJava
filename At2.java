import java.util.Scanner;

public class At2 { 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); int a, b, c; /* está declarando três variáveis inteiras */

        System.out.print("Digite o primeiro número: "); a = sc.nextInt();
        System.out.print("Digite o segundo número: "); b = sc.nextInt();
        System.out.print("Digite o terceiro número: "); c = sc.nextInt();

/*if só funciona se for verdadeira (se for verdadeira, vai ser executada apenas ela), else if seria
 * avaliado para saber se é falso ou não, se for falso vai seguir para else que só executa se nenhuma condição
 * anterior for executada.*/

        if (a > b && a > c) {
            System.out.println("O número maior seria: " + a);
            /*se a for maior que b e maior que c, então vai imprimir ele */

        } else if (b > a && b > c) {
            System.out.println("O número maior seria: " + b);
            /* mas se o b for maior que a e maior que c, então ele que vai ser impresso */

        } else { /* se if e else if não forem suficientes, vai apenas mostrar o c */
            System.out.println("O número maior seria: " + c);}
        sc.close();
    }
}

