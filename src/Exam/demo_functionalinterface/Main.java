package Exam.demo_functionalinterface;

public class Main {
    public static void main(String[] args) {
        //Không sử dụng biểu thức lambda
        IFunctional if1 = new IFunctional() {
            @Override
            public int add(int a, int b) {
                return a+b;
            }
        };
        System.out.println("Tong 2 so: 5 va 10"+if1.add(5,10));

        // Su dung lambda
        IFunctional if2 = (a,b)->{
            return a+b;
        };
        System.out.println("Tong 2 so: 10 va 20"+if2.add(10,20));

        // Lambda rut gon
        IFunctional if3 = (a,b) -> a+b;
        System.out.println("Tong 2 so: 20 va 30"+if3.add(20,30));
    }
}
