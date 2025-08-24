package Likelion.Day5_0822.Lotto;

public class Lotto {
    int num;

    //로또번호 뽑기
    public void drop() {
        num = (int)(Math.random()*45)+1;
    }
}
