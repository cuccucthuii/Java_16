package Exam.Demo_Static_Method;

public interface IDemo {
    // Trước java 8 chỉ chứa các hằng số và phương thức trừu tượng
    void inputData();
    void displayData();
    // Sau java 8 bổ sung các phương thức triển khai default và static
    default void hello(String name){
        System.out.println("hello" + name);
    }
}
