package HongongJava.Calculator;

public class CalculatorEx {
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();
        //main에 calculator 객체 생성
        //calculator로 사용자 정의타입지정 - 해당 클래스 필드, 메소드 사용

        myCalc.powerOn();
        //myCalc의 powerOn 리턴값이 없는 메소드 호출
        //지정해둔 출력문 실행

        Calculator.powerOff();
        //static 사용 시

        int result = myCalc.plus(10, 20);
        //정수타입 result는 myCalc의 plus 메소드를 호출해서 더한값을 result에 저장
        System.out.println("result : " + result);

        byte x = 10;
        byte y = 4;
        double result2 = myCalc.plus(x, y);
        //myCalc의 plus(byte, byte) 메소드를 호출 > 오버로딩된 메소드 실행
        //오버로딩 : 매개변수를 달리하는 생성자 여러개 선언, 같은 이름 메소드 여러개 정의
        System.out.println("result2 : " + result2);

        double result3 = myCalc.div(x, y);
        System.out.println("result3 : " + result3);

        myCalc.powerOff();

    }
}
