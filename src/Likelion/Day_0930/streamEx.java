package Likelion.Day_0930;

import java.util.*;
import java.util.stream.*;


public class streamEx {
    public static void main(String[] args) {
        //List 스트림 생성
        List<String> list = Arrays.asList("Java", "Python", "JavaScript");
        Stream<String> streamFromList = list.stream();

        //Set 스트림 생성
        Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3));
        Stream<Integer> streamFromSet = set.stream();

        //배열에서 스트림 생성
        String[] array = {"Spring", "Smmer", "Fall", "Winter"};
        Stream<String> streamFromArray = Arrays.stream(array);

        //부분 배열에서 스트림 생성
        Stream<String> partialStream = Arrays.stream(array,1,3);
        // Summer, Fall

        //스트림 정적 메소드
        //Stream.of() 사용
        Stream<Integer> numberStream = Stream.of(1, 2, 3);
        //Stream.iterate() - 무한 스트림 생성
        Stream<Integer> iterateStream = Stream.iterate(0, i -> i + 2).limit(10);
        //Stream.generate() - 무한 스트림 생성
        Stream<Double> randomStream = Stream.generate(Math::random).limit(5);

        //응용예제
        int[] iarr = {1, 2, 4, 5, 6, 7, 8, 0};

        // 짝수만 출력 - 스트림 없이
        for (int i : iarr) {
            if(i != 0 && i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println();
        // 스트림 이용해서
        Arrays.stream(iarr)
                .filter(n -> (n != 0) && (n % 2 == 0))
                .forEach(System.out::print);

        //filter
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 10);
        //짝수만 필터링
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers); //2,4,6,8,10

        //복합 조건 필터링
        List<Integer> filtered = numbers.stream()
                .filter(n -> n > 3)
                .filter(n -> n < 8)
                .collect(Collectors.toList());

        System.out.println("3 < n < : " + filtered); //4,5,6,7

        //flatMap (중첩된 리스트를 평탄화)
            List<List<String>> nestedList = Arrays.asList(
                    Arrays.asList("Apple","Banana"),
                    Arrays.asList("Apple","Banana"),
                    Arrays.asList("Elderberry","Fig")
            );

            List<String> flatList = nestedList.stream()
                    .flatMap(Collection::stream)
                    .collect(Collectors.toList());

            System.out.println(flatList);
            //// [Apple, Banana, Cherry, Date, Elderberry, Fig]

        List<String> fruits = Arrays.asList("Banana", "Apple", "Cherry", "Date");

        // 자연 순서 정렬 (오름차순)
        List<String> sortedAsc = fruits.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("오름차순: " + sortedAsc);
        // [Apple, Banana, Cherry, Date]

        // 역순 정렬 (내림차순)
        List<String> sortedDesc = fruits.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println("내림차순: " + sortedDesc);
        // [Date, Cherry, Banana, Apple]

        // 길이 기준 정렬
        List<String> sortedByLength = fruits.stream()
                .sorted(Comparator.comparingInt(String::length))
                //문자열 길이를 기준으로 비교하여 정렬
                .collect(Collectors.toList());

        System.out.println("길이순: " + sortedByLength);
        // [Date, Apple, Banana, Cherry]

        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5);

        // forEach - 최종 연산
        System.out.println("=== forEach 예시 ===");
        numbers.stream()
                // orEach = 요소 하나씩 꺼내서 지정한 동작 실행
                .forEach(n -> System.out.println("Number: " + n));

        // peek - 중간 연산 (디버깅용)
        System.out.println("\n=== peek 예시 ===");
        List<Integer> doubled = numbers.stream()
                .peek(n -> System.out.println("원본: " + n))
                .map(n -> n * 2)
                .peek(n -> System.out.println("두 배: " + n))
                .collect(Collectors.toList());

        System.out.println("최종 결과: " + doubled);

    }

}
