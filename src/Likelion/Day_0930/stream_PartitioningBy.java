package Likelion.Day_0930;

import java.util.*;
import java.util.stream.*;

public class stream_PartitioningBy {
    public static void main(String[] args) {
        // 1️⃣ 숫자 리스트 생성
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 2️⃣ 짝수와 홀수로 분할 (partitioningBy 사용)
        Map<Boolean, List<Integer>> evenOddPartition = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        // partitioningBy 조건: n % 2 == 0 → true = 짝수, false = 홀수
        // 결과: Map<Boolean, List<Integer>> { true=[짝수], false=[홀수] }

        // 결과 출력
        System.out.println("짝수: " + evenOddPartition.get(true));  // [2, 4, 6, 8, 10]
        System.out.println("홀수: " + evenOddPartition.get(false)); // [1, 3, 5, 7, 9]

        // 3️⃣ 학생 리스트 생성
        List<Student> students = Arrays.asList(
                new Student("Alice", 85),
                new Student("Bob", 65),
                new Student("Charlie", 75),
                new Student("David", 55)
        );

        // 4️⃣ 합격/불합격으로 분할
        Map<Boolean, List<Student>> passFail = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getScore() >= 70));
        // 조건: score >= 70 → true = 합격, false = 불합격
        // 결과: Map<Boolean, List<Student>> { true=[합격], false=[불합격] }

        // 5️⃣ 합격자 출력
        System.out.println("\n합격자:");
        passFail.get(true).forEach(s ->
                System.out.println(s.getName() + ": " + s.getScore())
        );

        // 6️⃣ 불합격자 출력
        System.out.println("\n불합격자:");
        passFail.get(false).forEach(s ->
                System.out.println(s.getName() + ": " + s.getScore())
        );
    }

    // Student 클래스 정의
    static class Student {
        private String name;
        private int score;

        // 생성자
        public Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        // getter 메서드
        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }
    }
}
