package Inflearn.Exam;

public class MovieRate {
    public static void main(String[] args) {
        //어바웃 타임 평점9,토이스토리 평점8, 고질라 평점7
        //double rating 이용 if 문 활용

        double rating = 7.3;

        if (rating <= 9) {
            System.out.println("'어바웃타임'을 추천합니다.");
        }
        if (rating <= 8) {
            System.out.println("'토이스토리'를 추천합니다.");
        }
        if (rating <= 7) {
            System.out.println("'고질라'를 추천합니다.");
        }
    }
}
