import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println(parenthesesCheck("(())"));
        System.out.println(reverseInteger(1234));
    }

    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        int balance = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                balance++;
            } else if (ch == ')') {
                balance--;
            }

            if (balance < 0) {
                return false;
            }
        }

        return balance == 0;
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String numStr = String.valueOf(n);
        String reversed = "";

        for (int i = numStr.length() - 1; i >= 0; i--) {
            reversed += numStr.charAt(i);
        }

        return reversed;
    }

    // 3. encryptThis
    public static String encryptThis(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            words[i] = encryptWord(words[i]);
        }

        return String.join(" ", words);
    }

    // Helper method for encryptThis
    public static String encryptWord(String word) {
        if (word.isEmpty()) {
            return "";
        }

        int firstCharCode = (int) word.charAt(0);

        if (word.length() == 1) {
            return String.valueOf(firstCharCode);
        }
        if (word.length() == 2) {
            return firstCharCode + "" + word.charAt(1);
        }

        char secondChar = word.charAt(1);
        char lastChar = word.charAt(word.length() - 1);
        String middle = word.substring(2, word.length() - 1);

        return firstCharCode + "" + lastChar + middle + secondChar;
    }

    // 4. decipherThis
    public static String decipherThis(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            words[i] = decipherWord(words[i]);
        }

        return String.join(" ", words);
    }

    // Helper method for decipherThis
    public static String decipherWord(String word) {
        if (word.isEmpty()) {
            return "";
        }

        int i = 0;
        while (i < word.length() && Character.isDigit(word.charAt(i))) {
            i++;
        }

        int charCode = Integer.parseInt(word.substring(0, i));
        char firstChar = (char) charCode;
        String rest = word.substring(i);

        if (rest.isEmpty()) {
            return String.valueOf(firstChar);
        }
        if (rest.length() == 1) {
            return firstChar + rest;
        }

        char secondChar = rest.charAt(0);
        char lastChar = rest.charAt(rest.length() - 1);
        String middle = rest.substring(1, rest.length() - 1);

        return firstChar + "" + lastChar + middle + secondChar;
    }

}
