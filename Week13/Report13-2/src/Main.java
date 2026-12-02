
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        String[] morse = {
                ".-", "-...", "-.-.", "-..", ".",
                "..-.", "--.", "....", "..", ".---",
                "-.-", ".-..", "--", "-.", "---",
                ".--.", "--.-", ".-.", "...", "-",
                "..-", "...-", ".--", "-..-", "-.--",
                "--.."
        };

        System.out.print("영어 문장을 입력하세요: ");
        String sentence = keyboard.nextLine();

        System.out.println("\n===== 모스 부호 변환 결과 =====");

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            ch = Character.toUpperCase(ch);

            if (ch >= 'A' && ch <= 'Z') {
                int index = ch - 'A';
                System.out.print(morse[index] + " ");
            }
            else if (ch == ' ') {
                System.out.print("/ ");
            }
            else {
                System.out.print("? ");
            }
        }

        System.out.println();

        keyboard.close();
    }
}
