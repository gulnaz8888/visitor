package clothing;

import java.util.Objects;

public final class Shoes implements ClothingItem {
    private final String id;
    private final String brand;
    private final int size;
    private final double price;

    public Shoes(String id, String brand, int size, double price) {
        this.id = Objects.requireNonNull(id);
        this.brand = Objects.requireNonNull(brand);
        this.size = size;
        this.price = price;
    }

    public int size() { return size; }
    @Override public String id() { return id; }
    @Override public String brand() { return brand; }
    @Override public double price() { return price; }

    @Override
    public void accept(ClothingVisitor visitor) {
        visitor.visit(this);
    }
}