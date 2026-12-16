import java.util.Scanner;

public class Strings {
    public static void concat(String a, String b) {
        System.out.println(a + b);
    }

    public static void concat(int a, int b, String c) {
        System.out.println(a + b + c);
    }

    public static void concat(String a, int b, String c) {
        System.out.println(a + b + c);
    }

    public static void concat(String a, int b, int c, String d) {
        System.out.println(a + b + c + d);
    }

    public static void printWords(String line) {
        System.out.println(line.replace(" ", "\n"));
    }

    public static String reverse(String line) {
        String s = "";
        for (int i = line.length() - 1; i >= 0; i--) {
            s = s + line.charAt(i);
        }
        return s;
    }

    public static int countSubString(String line, String token) {
        int count = 0;
        if (token.isEmpty()) {
            return 0;
        }
        for (int i = 0; i <= line.length() - token.length(); i++) {
            if (line.substring(i, i + token.length()).equals(token)) {
                count++;
            }
        }
        return count;
    }

    public static String upperCase(String line) {
        return line.toUpperCase();
    }

    public static StringBuilder upperCase(StringBuilder line) {
        for (int i = 0; i < line.length(); i++) {
            char c = Character.toUpperCase(line.charAt(i));
            line.setCharAt(i, c);
        }
        return line;
    }

    public static void printLine() {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        while (s.length() < 20) {
            s = s + "*";
        }
        System.out.println(s);
    }

    public static String removeA(String line) {
        return line.replace("a", "");
    }

    public static StringBuilder removeA(StringBuilder line) {
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == 'a') {
                line.deleteCharAt(i);
                i--;
            }
        }
        return line;
    }

    public static String replaceA(String line) {
        return line.replace('a', '*');
    }

    public static String longestWord(String line) {
        line = line.replace(".", "");
        String[] words = line.split(" ");
        String max = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > max.length()) {
                max = words[i];
            }
        }
        return max;
    }

    public static int findIndex(String line, String c) {
        return line.indexOf(c);
    }

    public static void printSubLine(String line, int n) {
        System.out.println(line.substring(0, n + 1));
    }

    public static void printSubLine(StringBuilder line, int n) {
        System.out.println(line.substring(0, n + 1));
    }

    public static boolean checkString(String line) {
        return line != null && !line.isEmpty();
    }

    public static String longestPart(String line) {
        String[] words = line.split(",");
        String max = "";
        for (int i = 0; i < words.length; i++) {
            String s = words[i].trim();
            if (s.length() > max.length()) {
                max = s;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        String line = "We are living in an yellow submarine. We don't have anything";

        concat("hello", "world");
        concat(1, 2, "hello");
        concat("1", 2, "hello");
        concat("hello", 1, 2, "world");

        printWords("We are living in");
        System.out.println(reverse("sample"));
        System.out.println(countSubString(line, "in"));

        System.out.println(upperCase("hello world"));
        System.out.println(upperCase(new StringBuilder("hello world")));

        printLine();

        System.out.println(removeA(line));
        System.out.println(removeA(new StringBuilder(line)));
        System.out.println(replaceA(line));

        System.out.println(longestWord(line));
        System.out.println(findIndex(line, "a"));

        printSubLine("hello world", 4);
        printSubLine(new StringBuilder("hello world"), 4);

        System.out.println(checkString("hello"));
        System.out.println(checkString(""));
        System.out.println(checkString(null));

        String text = "We, are, living, in an, yellow, submarine, We don't, have anything";
        System.out.println(longestPart(text));
    }
}