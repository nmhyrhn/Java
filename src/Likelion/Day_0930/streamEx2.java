package Likelion.Day_0930;

import java.util.*;
import java.util.stream.*;

public class streamEx2 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        //asList는 값을 가지고 list를 만들어준다

        // 스트림을 이용하여 처리
        Optional<Integer> max = numbers.stream()
                // 1. filter: 짝수만 남김
                .filter(n -> n % 2 == 0)
                // 2. map: 각 숫자에 3을 곱함
                .map(n -> n * 3)
                // 3. max: 최댓값 구함
                //    결과가 존재할 수도 있고 없을 수도 있으므로 Optional 반환
                //map에 n은 리스트/스트림의 각 요소, Map 자료구조의 키(k)나 값(v)이 아님
                .max(Integer::compareTo);
                //Comparable 인터페이스에서 제공하는 메소드
                //두 값을 비교해서 정렬이나 최대/최솟값 판단에 사용
                //Integer::compareTo는 두 Integer를 비교하라는 의미

        /* Optional<T>
           - 값이 있을 수도 있고 없을 수도 있는 객체를 나타내는 컨테이너
           - null 대신 안전하게 사용 가능
           - 주요 메소드:
             * isPresent() : 값이 있으면 true
             * get()       : 값을 가져옴
             * ifPresent(Consumer) : 값이 있으면 동작 수행
             * ifPresentOrElse(Consumer, Runnable) : 값이 있으면 하나 실행, 없으면 다른 하나 실행
        */

        // Optional에 값이 있으면 출력, 없으면 메시지 출력
        if (max.isPresent()) {
            System.out.println("최댓값: " + max.get());
            //Optional에서 꺼내야 함 → .get() 사용
        } else {
            System.out.println("리스트가 비어있습니다");
        }
    }
}