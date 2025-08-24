package Likelion.Day2_0819;

public class LeapYear {
    public static void main(String[] args) {
        //윤년조건
        //4로 나누어떨어지고, 100으로 나누어떨어지지 않거나
        //400으로 나누어떨어지는해

        int year = 2024;
        boolean isLeapYear;

        //if문으로 판별
        if( (year % 4 ==0 && year % 100 !=0) || (year % 400 ==0)) {
            isLeapYear = true;
        } else  {
            isLeapYear = false;
        }
        System.out.println(year + "년은" + (isLeapYear ? "윤년":" 평년") + "입니다.");

        //여러해 테스트
        int[] testYears = {2000, 1234, 2012, 1920, 2024};
        for (int testYear : testYears) {
            // ㄴ 향상된 for문(enhanced for loop)
            // for (타입변수 : 배열 또는 컬렉션)
            boolean leap = ((testYear % 4 == 0 && testYear % 100 != 0) || (testYear % 400 == 0));
            System.out.println(testYear + " : " + (leap ? "윤년" : "평년"));
        }

    }
}
