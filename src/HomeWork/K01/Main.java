package HomeWork.K01;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManagement pm = new ProductManagement();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.err.println("Please enter a number between 0 - 6");
            }catch (Exception e){
                System.err.println(e.getMessage());
            }
            switch (choice){
                case 1 -> pm.addProduct();
                case 2 -> pm.updateProduct(scanner);
                case 3 -> pm.deleteProduct(scanner);
                case 4 -> pm.displayProducts();
                case 5 -> pm.filterPriceGreaterThan100(scanner);
                case 6 -> pm.totalPrice();
                case 0 -> {
                    System.out.println("Good Bye!");
                    System.exit(0);
                }
                default -> System.err.println("Please enter a number between 0 - 6");
            }

        }while (true);
    }
}
