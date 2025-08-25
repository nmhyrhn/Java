package Likelion.Day2_0819;

public class NestedTernary {
    public static void main(String[] args) {
        int score = 87;

        //중첩 삼항 연상자
        String grade = (score >= 90) ? "A" :
                        (score >= 80) ? "B" :
                        (score >= 70) ? "C" : "F";

        System.out.println("학점 : " + grade);

        //더 읽기 쉬운 if-else if 권장
        String grade2;
        if (score >= 90) {
            grade2 = "A";
        } else if (score >= 80) {
            grade2 = "B";
        }  else if (score >= 70) {
            grade2 = "C";
        } else {
            grade2 = "F";
        }

        System.out.println("학점 : " + grade2);
    }
}
