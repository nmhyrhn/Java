package Likelion.Day_0930;

import java.util.*;
import java.util.stream.*;

public class stream_Collectors {
    public static void main(String[] args) {
        // 학생 리스트 생성
        List<Student> students = Arrays.asList(
                new Student("Alice", 85, "CS"),
                new Student("Bob", 92, "Math"),
                new Student("Charlie", 78, "CS"),
                new Student("David", 88, "Physics"),
                new Student("Eve", 95, "Math")
        );

        // 1️⃣ toList() 예제: 학생 이름만 추출하여 리스트로 수집
        List<String> names = students.stream()      // students 리스트를 스트림으로 변환
                .map(Student::getName)                  // 각 Student 객체에서 이름(name) 추출
                .collect(Collectors.toList());          // 결과를 List로 수집

        // 2️⃣ toSet() 예제: 학과(department)만 추출하여 Set으로 수집 (중복 제거)
        Set<String> departments = students.stream()
                .map(Student::getDepartment)           // 각 Student 객체에서 학과 추출
                .collect(Collectors.toSet());           // 결과를 Set으로 수집 → 중복 제거

        // 3️⃣ toMap() 예제: 이름을 key, 점수를 value로 Map 생성
        Map<String, Integer> nameToScore = students.stream()
                .collect(Collectors.toMap(
                        Student::getName,                  // key: 학생 이름
                        Student::getScore                  // value: 학생 점수
                ));

        // 4️⃣ joining() 예제: 모든 학생 이름을 쉼표로 연결한 문자열 생성
        String allNames = students.stream()
                .map(Student::getName)                  // 학생 이름만 추출
                .collect(Collectors.joining(", "));    // ", "로 연결하여 하나의 문자열 생성

        System.out.println("모든 학생: " + allNames);
        // 출력: 모든 학생: Alice, Bob, Charlie, David, Eve
    }

    // Student 클래스 정의
    static class Student {
        private String name;
        private int score;
        private String department;

        // 생성자
        public Student(String name, int score, String department) {
            this.name = name;
            this.score = score;
            this.department = department;
        }

        // getter 메서드
        public String getName() { return name; }
        public int getScore() { return score; }
        public String getDepartment() { return department; }
    }
}
