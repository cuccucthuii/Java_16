package HomeWork.G02;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {
    @Override
    public double caculateTotalValue(List<Product> products) {
        double total = products.stream().mapToDouble(Product::getPrice).sum();
        return total;
    }
}
