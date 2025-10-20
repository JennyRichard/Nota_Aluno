import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

            System.out.print("Digite a nota do 1º Semestre: ");
        Double nota1 = sc.nextDouble();

        System.out.print("Digite a nota de 2º Semesntre: ");
        Double nota2 = sc.nextDouble();

        double Recuperacao = 0;

        System.out.println();

        Double media = (nota1 + nota2 ) /2;

        if (media > 7 ) {
            System.out.printf("Sua nota foi de %.2f . PARABÉNS VOCÊ FOI \u001B[32mAPROVADO \u001B[0m",media);
            
        }
        else if (media >= 5 && media <7) {
            System.out.printf("Sua nota foi de %.2f , ficou de \u001B[31mRecuperação \u001B[0m %n",media);
            System.out.print("Digite a nota de Recuperação: ");
            Recuperacao = sc.nextDouble();
            System.out.println();
            if (Recuperacao <5) {
            System.out.printf("Sua nota foi de %.2f Você foi reprovado",Recuperacao);
            
        }
        else{
            System.out.printf("Sua nota foi %.2f Portanto PARABÉNS vc foi APROVADO!!!",Recuperacao);
            
        }
        } 
        
        
        sc.close();
            
        }

    
    }
        
    
        
        
    

