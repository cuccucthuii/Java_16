package HomeWork.K01;

import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;

    public Product() {
    }

    public Product(int id,String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void inputData(Scanner sc) {
        idInput(sc);
        nameInput(sc);
        priceInput(sc);
    }
    public void idInput(Scanner sc) {
        System.out.println("Enter product ID: ");
        do {
            try {
                this.id = Integer.parseInt(sc.nextLine());
                break;
            }catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }while (true);
    }
    public void nameInput(Scanner scanner){
        System.out.println("Enter your name: ");
        do {
            try {
                String name = scanner.nextLine();
                if (name.length() < 3) {
                    System.out.println("Name too short");
                }else{
                    this.name = name;
                    break;
                }
            }catch (Exception e){
                System.err.println(e.getMessage());
            }
        }while (true);
    }
    public void priceInput(Scanner scanner){
            System.out.println("Enter your price: ");
            do {
                try {
                    double price = Double.parseDouble(scanner.nextLine());
                    if (price < 0){
                        System.out.println("Price too small");
                    }else{
                        this.price = price;
                        break;
                    }
                }catch (Exception e){
                    System.err.println(e.getMessage());
                }
            }while (true);
    }



    @Override
    public String toString() {
        return "Product{" +
                "ID =" + id +
                " - name ='" + name + '\'' +
                " - price =" + price +
                '}';
    }
}
