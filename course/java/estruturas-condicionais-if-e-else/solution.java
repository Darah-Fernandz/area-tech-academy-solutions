import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        // TODO: Implementar a lógica usando IF e ELSE

        if (num1 > num2){

          System.out.println("O maior número é: " + num1);
      
        } else if (num2 > num1) {

            System.out.println("O maior número é: " + num2);

        } else {

            System.out.println("Ambos os números são iguais.");
        
        }
    }
}