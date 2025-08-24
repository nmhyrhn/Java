package Likelion.Day2_0819;              // 이 파일이 속한 패키지(폴더 구조) 이름을 선언

public class Calculator {                // Calculator라는 공개 클래스 선언(파일 이름과 같아야 함)
    public static void main(String[] args) { // 자바 프로그램 시작점(엔트리 포인트) 메서드
        int num1 = 10;                   // 첫 번째 피연산자: 정수 10
        int num2 = 3;                    // 두 번째 피연산자: 정수 3
        char operator = '/';             // 사용할 연산자 문자 하나 저장(여기선 나눗셈 '/')
        double result = 0;               // 계산 결과를 담을 변수(실수형). 초기값 0
        boolean validOperation = true;   // 연산 가능 여부 플래그. true면 정상, false면 출력 생략

        switch (operator) {              // operator 값에 따라 분기(+, -, *, / 중 하나)
            case '+':                    // operator가 '+'인 경우
                result = num1 + num2;    // 덧셈 수행
                break;                   // switch 문 탈출
            case  '-':                   // operator가 '-'인 경우
                result = num1 - num2;    // 뺄셈 수행
                break;                   // switch 문 탈출
            case '*':                    // operator가 '*'인 경우
                result = num1 * num2;    // 곱셈 수행
                break;                   // switch 문 탈출
            case  '/':                   // operator가 '/'인 경우
                if (num2 != 0) {         // 나눗셈에서 0으로 나누는지 체크
                    result = (double) num1 / num2; // 실수 나눗셈 위해 num1을 double로 캐스팅
                }else {                  // num2가 0이면
                    System.out.println("0으로 나눌 수 없습니다."); // 경고 메시지 출력
                    validOperation = false; // 잘못된 연산으로 표시(결과 출력 안 함)
                }
                break;                   // switch 문 탈출
            default:                     // 위 케이스에 해당하지 않는 모든 문자
                System.out.println("잘못된 연산자입니다."); // 연산자 오류 메시지
                validOperation = false;  // 잘못된 연산으로 표시
        }
        if (validOperation) {            // 연산이 유효하면
            System.out.println(          // 식과 결과를 한 줄로 출력
                    num1 + " " + operator + " " + num2 + " = " + result
            );
        }
    }
}
