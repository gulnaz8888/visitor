package clothing;

public final class ClothingDemo {
    public static void main(String[] args) {
        InventoryProcessor store = new InventoryProcessor();

        store.add(new Shirt("s1","Acme", "M", 29.99));
        store.add(new Pants("p1","DenimCo", 32, 49.50));
        store.add(new Shoes("sh1","Sneakz", 42, 89.00));

        DisplayVisitor display = new DisplayVisitor();
        PriceVisitor price = new PriceVisitor();

        store.apply(display);
        System.out.println("---");
        store.apply(price);

        System.out.printf("Total inventory price: $%.2f%n", price.totalPrice());
        System.out.println("Price by brand: " + price.priceByBrand());
    }
}