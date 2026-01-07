package Exam.Optional;

import java.util.Optional;

public class Demo {
    public static void main(String[] args) {
        String name = null;
//        System.out.println("In hoa ten: "+name.toUpperCase());

        // Khoi tao optional
        //1. O cchua gia tri
        Optional<String> optional1 = Optional.of("Phan CHi Kien");

        //2. Optional co chua gia tri null
        Optional<String> optional2 = Optional.ofNullable(null);

        //3. Optional empty
        Optional<String> optional3 = Optional.empty();

        if (optional1.isPresent()){
            System.out.println("Ten la: "+optional1.get());
        }

        optional1.ifPresent(System.out::println);

        // orElseGet
        optional2.ifPresentOrElse(System.out::println,()->{
            System.out.println("Không có giá trị");
        });

        // orElseNull
    }
}
