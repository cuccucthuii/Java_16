package HomeWork.K01;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductManagement {
    private HashMap<Integer, Product> products = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void addProduct() {
        Product product = new Product();
        product.inputData(scanner);
        if (products.containsKey(product.getId())) {
            System.err.println("Product with id " + product.getId() + " already exists");
            return;
        }
        products.put(product.getId(), product);
        System.out.println("Product with id " + product.getId() + " has been added");
    }

    public void updateProduct(Scanner scanner) {
        System.out.println("Enter the id of the product you would like to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        Product product = products.get(id);
        if (product == null) {
            System.err.println("Product with id " + id + " does not exist");
            return;
        } else {
            do {
                System.out.println("Updated Information Product");
                System.out.println("1. Name");
                System.out.println("2. Price");
                System.out.println("3. Exits");
                System.out.println("Enter: ");
                int input = Integer.parseInt(scanner.nextLine());
                switch (input) {
                    case 1:
                        System.out.println("Enter your name: ");
                        do {
                            try {
                                String name = scanner.nextLine();
                                if (name.length() < 3) {
                                    System.out.println("Name too short");
                                }else{
                                    product.setName(name);
                                    break;
                                }
                            }catch (Exception e){
                                System.err.println(e.getMessage());
                            }
                        }while (true);
                        break;
                    case 2:
                        System.out.println("Enter your price: ");
                        do {
                            try {
                                double price = Double.parseDouble(scanner.nextLine());
                                if (price < 0){
                                    System.out.println("Price too small");
                                }else{
                                    product.setPrice(price);
                                    break;
                                }
                            }catch (Exception e){
                                System.err.println(e.getMessage());
                            }
                        }while (true);
                        break;
                    case 3:
                        return;
                    default:
                        System.err.println("Enter a valid choice");
                }
            } while (true);
        }
    }

    public void deleteProduct(Scanner scanner) {
        System.out.println("Enter the id of the product you would like to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (products.containsKey(id)) {
            products.remove(id);
        }else {
            System.err.println("Product with id " + id + " does not exist");
        }
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("There are no products in the system");
            return;
        }
        products.values().forEach(System.out::println);
    }

    public void filterPriceGreaterThan100(Scanner scanner) {
        if (products.isEmpty()) {
            System.out.println("There are no products in the system");
            return;
        }
        products.values().stream()
                .filter(product -> product.getPrice() > 100)
                .forEach(System.out::println);
    }
    public void totalPrice() {
        if (products.isEmpty()) {
            System.out.println("There are no products in the system");
            return;
        }
        double total = products.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Total price is " + total);
    }

}
