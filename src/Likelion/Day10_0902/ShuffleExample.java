package Likelion.Day10_0902;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShuffleExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        //List<Integer> = 정수 리스트 타입 (인터페이스)
        for (int i = 1; i <= 10; i++) {
            numbers.add(i); // 1부터 10까지 숫자를 리스트에 추가
        }
        System.out.println("원래 순서: " + numbers);
        Collections.shuffle(numbers);
        //Collections라는 도구 클래스 안에 있는 shuffle 기능을 사용
        System.out.println("섞은 후: " + numbers);
    }
}