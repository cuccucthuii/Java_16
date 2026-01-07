package HomeWork.G02;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductProcessor pp = new ProductProcessorImpl();

        List<Product> products = new ArrayList<>();
        products.add(new Product("Bánh Mì",20));
        products.add(new Product("Bánh ngọt",30));
        products.add(new Product("mì tôm",5));
        products.add(new Product("Gà tần",200));
        products.add(new Product("Phở",150));

        if (pp.hasExpensiveProduct(products)) {
            System.out.println("Has expensive product");
            pp.printExpensivePrducts(products);

        }else{
            System.out.println("Không có sản phẩm đắt tiền!");
        }

        System.out.println("Total value: " + pp.caculateTotalValue(products));

        System.out.println("Danh sách sản phẩm");

        ProductProcessor.printProductList(products);
    }
}
