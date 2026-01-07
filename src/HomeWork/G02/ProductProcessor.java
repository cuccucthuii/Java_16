package HomeWork.G02;

import java.util.List;
import java.util.function.Predicate;

public interface ProductProcessor {
    double caculateTotalValue(List<Product> products);

    static void printProductList(List<Product> products){
        if(products.isEmpty()){
            System.out.println("No products found");
            return;
        }
        products.forEach(System.out::println);
    }

    default boolean hasExpensiveProduct(List<Product> products){
        Predicate<Product> productPredicate = p -> p.getPrice() > 100;
        return products.stream().anyMatch(productPredicate);
    }

    default void printExpensivePrducts(List<Product> products){
        if(products.isEmpty()){
            System.out.println("No products found");
            return;
        }
        Predicate<Product> productPredicate = p -> p.getPrice() > 100;
        products.stream().filter(productPredicate).forEach(System.out::println);
    }
}
