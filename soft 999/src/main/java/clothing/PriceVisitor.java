package clothing;

import java.util.*;

public final class PriceVisitor implements ClothingVisitor {
    private final Map<String, Double> byBrand = new LinkedHashMap<>();
    private double total = 0.0;

    @Override
    public void visit(Shirt shirt) {
        add(shirt.brand(), shirt.price());
    }

    @Override
    public void visit(Pants pants) {
        add(pants.brand(), pants.price());
    }

    @Override
    public void visit(Shoes shoes) {
        add(shoes.brand(), shoes.price());
    }

    private void add(String brand, double price) {
        total += price;
        byBrand.put(brand, byBrand.getOrDefault(brand, 0.0) + price);
    }

    public double totalPrice() { return total; }
    public Map<String, Double> priceByBrand() { return Collections.unmodifiableMap(byBrand); }
}