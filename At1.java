    import java.util.Scanner; /* 'Scanner' serve para ler a entrada do usuário, enquanto 'java.lang.Math' traz funções matemáticas */
import java.lang.Math;

public class At1 { /* definição da classe */
    public static void main(String[] args) { /* ponto de entrada do programa. */
        
        Scanner sc = new Scanner(System.in); /* 'Scanner sc' para leitura */
        
        System.out.print("Digite o número de lados: "); int n = sc.nextInt();
        System.out.print("Digite a medida do lado: "); double lado = sc.nextDouble();

        if (n < 3) { 
            System.out.println("Não é um polígono");

        } else if (n == 3) { /*fórmula de heron é usada quando a altura do triângulo não é conhecida. */
            
            double a = lado, b = lado, c = lado; /* 'a=b=c=lado' que assume um triângulo equilátero com todos os lados iguais */
            double s = (a+b+c)/2; /* teorema de heron que permite calcular a área de um triângulo apenas com a,b,c.*/

            /*fórmula: A = √s(s − a)(s − b)(s − c) são os comprimentos dos lados do triângulo e s é semiperímetro.*/

            double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));

            System.out.println("TRIÂNGULO - Área: " + area);
            /* caso o número de lados for igual a 3, será um triângulo, então depende do número digitado pelo usuário. */
       
        } else if (n == 4) { /* comparação de dois valores, se n for igual a 4, será um quadrado. */
            System.out.println("QUADRADO - Área: " + (lado*lado));

        } else if (n == 5) { /* comparação de dois valores, se n for igual a 5, será um pentágono */
            
            double area = (5 * lado * lado) / (4 * Math.tan(Math.PI/5));
             /* cálculo utilizado para pentagono regular (todos os lados são iguais), um pentágono regular pode ser dividido por 5 triângulos 
             isósceles iguais ligand cada o centro em cada vértice, a fórmula seria: A= (5*lado²) / (4*tangente (PI/5))  */
            System.out.println("PENTÁGONO - Área: " + area);

        } else { /* Mas, se o usuário colocar um valor que não seja 3, 4 ou 5, não vai ter o cálculo da área. */
            System.out.println("Polígono não identificado");
        }
        sc.close(); /* Para fechar o Scanner e melhorar desempenho. */ }
}