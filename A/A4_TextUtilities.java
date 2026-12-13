import java.util.*;
public class A4_TextUtilities {
    static int countWords(String sentence) {
        int count = 0;
        boolean insideWord = false;

        for (int i = 0; i < sentence.length(); i++) {
            if (Character.isWhitespace(sentence.charAt(i))) {
                insideWord = false;
            } else if (!insideWord) {
                count++;
                insideWord = true;
            }
        }
        return count;
    }

    static String reverseWords(String sentence) {
        StringBuilder result = new StringBuilder();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i <= sentence.length(); i++) {
            if (i == sentence.length() || Character.isWhitespace(sentence.charAt(i))) {
                result.append(word.reverse());
                word.setLength(0);

                if (i < sentence.length()) {
                    result.append(sentence.charAt(i));
                }
            } else {
                word.append(sentence.charAt(i));
            }
        }
        return result.toString().trim();
    }

    static String toTitleCase(String sentence) {
        StringBuilder result = new StringBuilder();
        boolean newWord = true;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (Character.isWhitespace(ch)) {
                result.append(ch);
                newWord = true;
            } else {
                if (newWord) {
                    result.append(Character.toUpperCase(ch));
                    newWord = false;
                } else {
                    result.append(Character.toLowerCase(ch));
                }
            }
        }
        return result.toString();
    }

    static boolean isPangram(String sentence) {
        boolean[] alphabet = new boolean[26];
        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = Character.toLowerCase(sentence.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                int index = ch - 'a';
                if (!alphabet[index]) {
                    alphabet[index] = true;
                    count++;
                }
            }
        }
        return count == 26;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        System.out.println("Word Count: " + countWords(sentence));
        System.out.println("Reversed Words: " + reverseWords(sentence));
        System.out.println("Title Case: " + toTitleCase(sentence));
        System.out.println("Pangram: " + (isPangram(sentence) ? "Yes" : "No"));
    }
}
