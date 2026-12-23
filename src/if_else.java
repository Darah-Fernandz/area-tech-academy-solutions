public class if_else {
    public static void main(String[] args) {

        double nota = 10;

        if (nota >= 6.0 && nota < 7.0){

            System.out.println("APROVED: THAT WAS CLOSE");

        } else if (nota >= 7.0 && nota < 8.0) {

            System.out.println("APROVED: OK");

        } else if (nota >= 8.0 && nota < 9.0) {

            System.out.println("APROVED: GOOD");

        } else if (nota >= 9.0 && nota <= 10.0) {

            System.out.println("APROVED: EXCELENT");

        } else {

            System.out.println("REPROVED: TRY HARDER");
        }

    }
}
