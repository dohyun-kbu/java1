
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        int[][] data = new int[2][2];
        int[][] result = new int[4][4];

        // 2x2 행렬 입력
        System.out.println("2x2 행렬의 값을 입력하세요.");

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                System.out.print("data[" + row + "][" + col + "] : ");
                data[row][col] = keyboard.nextInt();
            }
        }

        // 4x4 행렬 만들기
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {

                // 1배 행렬
                result[row][col] = data[row][col];

                // 2배 행렬
                result[row][col + 2] = data[row][col] * 2;

                // 3배 행렬
                result[row + 2][col] = data[row][col] * 3;

                // 4배 행렬
                result[row + 2][col + 2] = data[row][col] * 4;
            }
        }

        // 4x4 행렬 출력
        System.out.println("\n===== 완성된 4x4 행렬 =====");

        for (int row = 0; row < result.length; row++) {
            for (int col = 0; col < result[row].length; col++) {
                System.out.print(result[row][col] + "\t");
            }

            System.out.println();
        }

        keyboard.close();
    }
}
