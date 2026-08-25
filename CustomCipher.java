import java.util.Scanner;

public class CustomCipher {
    public static String encrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            // Only alphabetic characters should shift
            if (Character.isLetter(ch)) {
                // For even positions -> shift 2 forward
                // For odd positions -> shift 3 backward
                int shift = (i % 2 == 0) ? 2 : -3;
                result.append(applyShift(ch, shift));
            } else {
                // Others remain unchanged
                result.append(ch);
            }
        }
        return result.toString();
    }

    private static char applyShift(char ch, int shift) {
        char base = Character.isUpperCase(ch) ? 'A' : 'a';
        // Formula to handle shifting and alphabet wrapping
        return (char) ((ch - base + shift + 26) % 26 + base);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text to encrypt: ");
        String input = scanner.nextLine();

        String encrypted = encrypt(input);
        
        System.out.println("Input: " + input);
        System.out.println("Output: " + encrypted);

        scanner.close();
    }
}
