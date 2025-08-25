package Likelion.Day2_0819;

import java.util.Scanner;

public class ScannerEx {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 정수 입력 받기
        System.out.print("정수를 입력하세요: ");
        int number = scanner.nextInt(); // 사용자가 콘솔에 입력
        System.out.println("입력한 정수: " + number);

        scanner.nextLine(); // 버퍼 정리 (nextInt 후에 nextLine 쓸 때 필요)

        // 문자열 입력 받기
        System.out.print("문자열을 입력하세요: ");
        String text = scanner.nextLine();
        System.out.println("입력한 문자열: " + text);

        scanner.close();
    }
}
