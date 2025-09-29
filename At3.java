import java.util.Scanner; 
public class At3 {    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b, c;
        /* usa next.double para ler um número decimal com casas decimais e next.int para ler número inteiro,
         * então se for digitado um número decimal em next.int o programa não lê. */
        System.out.print("Digite o lado A: "); a = sc.nextDouble(); 
        System.out.print("Digite o lado B: "); b = sc.nextDouble();
        System.out.print("Digite o lado C: "); c = sc.nextDouble();

        if (a >= b + c || b >= a + c || c >= a + b) {
            /* se a,b,c tiverem valores diferentes então não é um triangulo.
            para formar um triângulo, cada lado deve ser menor que a soma dos outros dois */
            System.out.println("Não é um triângulo");
        
        /* comparação de igualdade, se a for igual a b e b for igual a c, é um equilátero que tem todos os lados iguais*/
        } else if (a == b && b == c) {
            System.out.println("Equilátero");
        /* comparação de igualdade, se a for igual a b, ou a for igual a c, ou b for igual a c, então tem pelo menos dois lados iguais, 
        se tornando um isósceles.*/
        } else if (a == b || a == c || b == c) {
            System.out.println("Isósceles");
        /* se não for igual if ou else if, então todos os lados serão diferentes, sendo um escaleno. */
        } else {
            System.out.println("Escaleno");

        sc.close();
    }
}
}

