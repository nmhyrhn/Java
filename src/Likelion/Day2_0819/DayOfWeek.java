package Likelion.Day2_0819;

public class DayOfWeek {
    public static void main(String[] args) {
        int daynumber = 3;
        String dayName;

        //if-else 방식
        if (daynumber == 1) {
            dayName = "월요일";
        } else if (daynumber == 2) {
            dayName = "화요일";
        } else if (daynumber == 3) {
            dayName = "수요일";
        } else if (daynumber == 4) {
            dayName = "목요일";
        } else if (daynumber == 5) {
            dayName = "금요일";
        } else if (daynumber == 6) {
            dayName = "토요일";
        } else {
            dayName = "일요일";
        }

        System.out.println("if-else: " + dayName);

        //Switch 방식
        switch (daynumber) {
            case 1: dayName = "월요일"; break;
            case 2: dayName = "화요일"; break;
            case 3: dayName = "수요일"; break;
            case 4: dayName = "목요일"; break;
            case 5: dayName = "금요일"; break;
            case 6: dayName = "토요일"; break;
            case 7: dayName = "일요일"; break;
            default:dayName = "잘못된 입력"; break;
        }

        System.out.println("switch : " + dayName);

        //주말 여부 판별 ( 삼항연산자)
        String weekendCheck = (daynumber == 6 || daynumber == 7) ? "주말" : "평일";
        System.out.println("구분 :" + weekendCheck);

    }
}
