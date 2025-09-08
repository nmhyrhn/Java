package HongongJava;

import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        boolean run = true; //run 값은 true 초기화 , while문 제어용 변수
        int studentNum = 0; //정수타입 studentNum 값 0 초기화
        int[] scores = null; //정수타입 배열 참조변수 scores를 null 초기화 ,
        Scanner scanner = new Scanner(System.in);
        //Scanner 참조타입 scanner 참조변수는 Scanner로 콘솔값 입럭 받음

        while (run) { //while문은 true일 경우만 실행됨
            System.out.println("----------------------------------------------");
            System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
            System.out.println("----------------------------------------------");

            System.out.println("선택> : ");

            int selectNo = Integer.parseInt(scanner.nextLine());
            //정수타입 selectNo은 scanner로 문자열을 받아 int 형태로 형변환

            if (selectNo == 1) {
                System.out.println("학생수> :");
                studentNum = Integer.parseInt(scanner.nextLine());
                //정수타입 selectNum은 scanner로 문자열을 받아 int 형태로 형변환
                scores = new int[studentNum];
                //scores 참조변수는 int[studentNum의 입력값]의 배열을 가짐
                //scores 참조변수에 studentNum 크기의 int 배열 객체가 생성되어 할당됨
            } else if (selectNo == 2) {
                for (int i = 0; i < scores.length; i++) {
                    System.out.println("scores[" + i + "]> " );
                    scores[i] = Integer.parseInt(scanner.nextLine());
                    //입력한 문자열을 정수로 변환해서 scores[i]에 저장
                }
            } else if (selectNo == 3) {
                for (int i = 0; i < scores.length; i++) {
                    System.out.println("scores[" + i + "]: " +  scores[i] );
                    //scores에 저장된 배열값을 인덱스값에 맞게 출력
                }
            }  else if (selectNo == 4) {
                int max = 0 ;
                int sum = 0;
                double avg = 0;
                for (int i = 0; i < scores.length; i++) {
                    max = (max < scores[i]) ? scores[i] : max;
                    //max보다 scores[i]값이 크면 scores[i]를 대입 아니면 max 유지
                    sum += scores[i]; // scores값은 sum에 누적합산함
                }
                avg = (double) sum / studentNum;
                //studentNum 수 많큼 sum 값을 실수형태로 나눔
                System.out.println("최고 점수: "+max);
                System.out.println("평균 점수: "+avg);
            } else if (selectNo == 5) {
                run = false;
                //run 값을 false로 지정하여 while문 탈출시킴
            }
        }
        System.out.println("프로그램 종료");
    }
}
