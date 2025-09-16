package HongongJava.Calculator;

public class Calculator {
    //calculator 클래스 생성
    void powerOn(){
        //리턴값이 없는 powerOn 메소드 생성
        System.out.println("전원을 켭니다.");
    }

    int plus(int x, int y){
        //정수타입 메소드 생성, 매개값도 정수로 지정
        int result = x+y;
        return result;
        //x+y로 반환함
    }

    double div(int x, int y){
        //실수타입 메소드 생성, 매개값은 정수로 지정됨
        double result = (double)x / (double)y ;
        //매개값이 정수이기에 실수로 형변환해줌
        return result;
    }

    static void powerOff() {
        System.out.println("전원을 끕니다.");
    }

}
