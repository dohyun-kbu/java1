
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        String[][] timetable = new String[5][6];
        String[] days = {"월", "화", "수", "목", "금"};

        // 시간표 초기화
        for (int row = 0; row < timetable.length; row++) {
            for (int col = 0; col < timetable[row].length; col++) {
                timetable[row][col] = "";
            }
        }

        while (true) {
            System.out.println("\n===== 시간표 입력 =====");
            System.out.print("과목명 입력 (종료 입력 시 끝): ");
            String subject = keyboard.nextLine();

            if (subject.equals("종료")) {
                break;
            }

            // 과목 중복 검사
            boolean duplicate = false;

            for (int row = 0; row < timetable.length; row++) {
                for (int col = 0; col < timetable[row].length; col++) {
                    if (timetable[row][col].equals(subject)) {
                        duplicate = true;
                    }
                }
            }

            if (duplicate) {
                System.out.println("이미 등록된 과목입니다.");
                continue;
            }

            System.out.print("요일 입력 (월~금): ");
            String day = keyboard.nextLine();

            int dayIndex = -1;

            for (int i = 0; i < days.length; i++) {
                if (days[i].equals(day)) {
                    dayIndex = i;
                }
            }

            if (dayIndex == -1) {
                System.out.println("잘못된 요일입니다.");
                continue;
            }

            System.out.print("교시 입력 (1~6): ");

            int period;

            try {
                period = Integer.parseInt(keyboard.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력하세요.");
                continue;
            }

            if (period < 1 || period > 6) {
                System.out.println("잘못된 교시입니다.");
                continue;
            }

            // 시간 중복 검사
            if (!timetable[dayIndex][period - 1].equals("")) {
                System.out.println("이미 수업이 등록된 시간입니다.");
                continue;
            }

            timetable[dayIndex][period - 1] = subject;

            System.out.println("과목 등록이 완료되었습니다.");
        }

        // 전체 시간표 출력
        System.out.println("\n========== 전체 시간표 ==========");
        System.out.print("요일\\교시\t");

        for (int col = 1; col <= 6; col++) {
            System.out.print(col + "교시\t");
        }

        System.out.println();

        for (int row = 0; row < timetable.length; row++) {
            System.out.print(days[row] + "\t");

            for (int col = 0; col < timetable[row].length; col++) {
                if (timetable[row][col].equals("")) {
                    System.out.print("-\t");
                } else {
                    System.out.print(timetable[row][col] + "\t");
                }
            }

            System.out.println();
        }

        keyboard.close();
    }
}
