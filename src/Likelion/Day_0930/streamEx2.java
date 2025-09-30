package Likelion.Day_0930;

import java.util.*;
import java.util.stream.*;

public class streamEx2 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        Optional<Integer> max = numbers.stream()
                .filter(n -> n % 2 == 0)  // 짝수만 걸러냄
                .map(n -> n * 3)          // 3을 곱함
                .max(Integer::compareTo); // 최댓값 구함

        // 결과 출력
        if (max.isPresent()) {
            System.out.println("최댓값: " + max.get());
        } else {
            System.out.println("리스트가 비어있습니다");
        }
    }
}
