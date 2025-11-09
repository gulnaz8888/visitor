package clothing;

public interface ClothingItem {
    void accept(ClothingVisitor visitor);
    String id();
    String brand();
    double price();
}