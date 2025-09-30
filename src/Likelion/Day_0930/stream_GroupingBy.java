package Likelion.Day_0930;

import java.util.*;
import java.util.stream.*;

public class stream_GroupingBy {
    public static void main(String[] args) {
        // 직원(Employee) 리스트 생성
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 5000),
                new Employee("Bob", "HR", 4000),
                new Employee("Charlie", "IT", 5500),
                new Employee("David", "HR", 4500),
                new Employee("Eve", "Sales", 4800)
        );

        // 1️⃣ 부서별 그룹화: 각 부서를 key로, 해당 부서 직원 리스트를 value로 하는 Map 생성
        Map<String, List<Employee>> byDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println("부서별 직원:");
        byDepartment.forEach((dept, emps) -> {
            // 각 부서 이름과, 그 부서 직원 이름 리스트 출력
            System.out.println(dept + ": " +
                    emps.stream()
                            .map(Employee::getName)                // 직원 객체에서 이름만 추출
                            .collect(Collectors.toList()));       // 이름을 리스트로 수집
        });

        // 2️⃣ 부서별 평균 급여 계산: 각 부서를 key로, 평균 급여를 value로 하는 Map 생성
        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,                   // 부서 기준 그룹화
                        Collectors.averagingDouble(Employee::getSalary) // 각 그룹의 평균 급여 계산
                ));

        System.out.println("\n부서별 평균 급여:");
        avgSalaryByDept.forEach((dept, avg) ->
                System.out.println(dept + ": " + avg)
        );

        // 3️⃣ 다단계 그룹화: 부서를 기준으로 그룹화하고, 각 그룹을 급여 > 4500 여부로 다시 분할
        Map<String, Map<Boolean, List<Employee>>> complexGrouping =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,                   // 1차 그룹: 부서
                                Collectors.partitioningBy(e -> e.getSalary() > 4500) // 2차 그룹: 급여 4500 초과 여부
                        ));
        // 결과 구조 예시:
        // {
        //   "IT" = { true=[Alice, Charlie], false=[] },
        //   "HR" = { true=[], false=[Bob, David] },
        //   "Sales" = { true=[Eve], false=[] }
        // }
    }

    // Employee 클래스 정의
    static class Employee {
        private String name;
        private String department;
        private double salary;

        // 생성자
        public Employee(String name, String department, double salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        // getter 메서드
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
    }
}
