import java.util.Scanner;

public class CharacterCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String sentence = input.nextLine();

        System.out.println("Enter letter: ");
        char letter = input.next().charAt(0);

        int count = 0;
        for(int i = 0; i < sentence.length(); i++) {
            if(Character.toLowerCase(sentence.charAt(i)) == Character.toLowerCase(letter)) {
                count++;
            }
        }
        System.out.println("The letter '" + letter + "' occurred " + count + " time/s.");

        input.close();
    }
}
