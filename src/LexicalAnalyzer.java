import java.util.Scanner;

public class LexicalAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Source Language: ");
        String input = sc.nextLine().trim();

        String[] lexemes = input.split("(?=;)|(?<=;)|(?==)|(?<==)|\\s+");
        System.out.print("Output is: ");

        for (String lexeme : lexemes) {
            lexeme = lexeme.trim();
            if (lexeme.isEmpty()) continue;

            if (lexeme.matches("int|double|char|String"))
                System.out.print("<data_type> ");
            else if (lexeme.equals("="))
                System.out.print("<assignment_operator> ");
            else if (lexeme.equals(";"))
                System.out.print("<delimiter>");
            else if (lexeme.matches("[0-9]+(\\.[0-9]+)?|\".*\"|'.'"))
                System.out.print("<value> ");
            else
                System.out.print("<identifier> ");
        }

        System.out.println();
        sc.close();
    }
}