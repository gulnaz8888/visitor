package clothing;

import java.util.Objects;

public final class Pants implements ClothingItem {
    private final String id;
    private final String brand;
    private final int waist;
    private final double price;

    public Pants(String id, String brand, int waist, double price) {
        this.id = Objects.requireNonNull(id);
        this.brand = Objects.requireNonNull(brand);
        this.waist = waist;
        this.price = price;
    }

    public int waist() { return waist; }
    @Override public String id() { return id; }
    @Override public String brand() { return brand; }
    @Override public double price() { return price; }

    @Override
    public void accept(ClothingVisitor visitor) {
        visitor.visit(this);
    }
}