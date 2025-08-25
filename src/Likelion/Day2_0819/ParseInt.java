package Likelion.Day2_0819;

public class ParseInt {
    public static void main(String[] args) {
        // args[0]은 프로그램 실행할 때 전달한 첫 번째 문자열 인자
        // 예) java ParseIntExample 100  실행하면 args[0] = "100"
        if (args.length > 0) { // 인자가 있는지 확인
            String input = args[0]; // 문자열
            int number = Integer.parseInt(input); // 정수 변환
            System.out.println("입력받은 숫자: " + number);
        } else {
            System.out.println("명령줄 인자가 없습니다.");
            System.out.println("예: java ParseIntExample 100");
        }
    }
}