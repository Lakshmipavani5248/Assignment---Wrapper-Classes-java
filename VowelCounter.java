import java.util.Scanner;

public class VowelCounter 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int vowelCount = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isLetter(ch)) {
                
                char lowerCh = Character.toLowerCase(ch);

                if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' ||
                    lowerCh == 'o' || lowerCh == 'u') {
                    vowelCount++;
                }
            }
        }

        System.out.println("Number of vowels: " + vowelCount);
    }
}
