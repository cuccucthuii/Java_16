package Exam.Demo_Static_Method;

public class Demo02 implements IDemo{
    @Override
    public void inputData() {

    }

    @Override
    public void displayData() {

    }
    // Opt2: Kế thừa và ghi đè
    public void hello(String name) {
        System.out.println("Ghi de phuong thuc Idemo");
    }
}
