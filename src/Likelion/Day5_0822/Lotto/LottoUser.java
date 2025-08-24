package Likelion.Day5_0822.LottoExam;

public class LottoUser {
    public static void main(String[] args) {
        Lotto lotto = new Lotto();

        //6개 번호 출력
        for (int i = 0; i < 6; i++) {
            lotto.drop();
            System.out.println(lotto.num + "\t");
        }

    }
}
