package clothing;

import java.util.Objects;

public final class Shirt implements ClothingItem {
    private final String id;
    private final String brand;
    private final String size;
    private final double price;

    public Shirt(String id, String brand, String size, double price) {
        this.id = Objects.requireNonNull(id);
        this.brand = Objects.requireNonNull(brand);
        this.size = Objects.requireNonNull(size);
        this.price = price;
    }

    public String size() { return size; }
    @Override public String id() { return id; }
    @Override public String brand() { return brand; }
    @Override public double price() { return price; }

    @Override
    public void accept(ClothingVisitor visitor) {
        visitor.visit(this);
    }
}