package HomeWork.Xs01;

import java.util.*;
import java.util.stream.Collectors;

public class StudentStatistics {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", "IT", 8.5),
                new Student("Bob", "Finance", 7.0),
                new Student("Charlie", "IT", 9.0),
                new Student("David", "Marketing", 6.5),
                new Student("Eve", "Finance", 8.0),
                new Student("Frank", "IT", 7.5),
                new Student("Grace", "Marketing", 9.2),
                new Student("Hannah", "HR", 6.8),
                new Student("Ivan", "Finance", 7.5),
                new Student("Judy", "HR", 8.1)
        );

        Map<String, Long> majorCount = students.stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));

        Map<String, Long> sortedMajorCount = majorCount.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        sortedMajorCount.forEach((major, count) ->
                System.out.println("Chuyên ngành: " + major + " | Số lượng sinh viên: " + count)
        );
    }
}
