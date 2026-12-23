import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        // TODO: implementar a lógica de saudação usando for
        for(int i = 0; i < 1; i++) {
           System.out.println("Hello, " + name + "!");
        }
        scanner.close();
    }
}