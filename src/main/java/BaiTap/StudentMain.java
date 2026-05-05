package BaiTap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StudentMain {
    public static void main(String[] args) {
        List<Student> s = new ArrayList<>();
        s.add(new Student("Bob", 8));
        s.add(new Student("Jame", 9));
        s.add(new Student("Maris", 5.6));
        s.add(new Student("Jons", 7));
        s.add(new Student("Kevin", 7.5));
        s.add(new Student("Harry", 10));
        //In danh sách tên các sinh viên có điểm trung bình lớn 8
        List<String> name = s.stream()
                .filter(st -> st.getScore()>=4)
                .map(Student::getName)
                .collect(Collectors.toList());
        name.stream().forEach(System.out::println);

//        System.out.println(name);
//        s.stream()
//                .filter(st -> st.getScore()>=8)
//                .map(Student::getName)
//                .forEach(System.out::println);
        //Lấy 3 số chẵn đầu từ 1 đến vô hjan in ra
        Stream.iterate(1, n -> n + 1)
                .filter(n -> n % 2 == 0)
                .limit(3)
                .forEach(System.out::println);

//        Stream.iterate(2, n -> n + 2)
//                .limit(3)
//                .forEach(System.out::println);

        // Cho danh sách số nguyên, hãy tìm các số khác nhau, bình phương lên, bỏ qua 2 số, và lấy 4
        // số tiếp theo.

        List<Integer> n = Arrays.asList(3, 3, 4, 3, 4, 4, 5, 6, 8);

        n.stream()
                .distinct()
                .map(x -> x*x)
                .skip(2)
                .limit(4)
                .forEach(System.out::println);

        //Tính điểm trung bình của các sinh viên có điểm > 5
        double avgScore = s.stream()
                .filter(st -> st.getScore() > 5)
                .mapToDouble(Student::getScore)
                .average()
                .orElse(0.0);

        System.out.println("Điểm trung bình: " + avgScore);

        //Gom tất cả sinh viên thành 1 chuỗi, phân cách bằng dấu phẩy
        List<String> str = s.stream()
                .map(Student::getName)
                .collect(Collectors.joining());
        str.stream().forEach(System.out::println);
    }
}
