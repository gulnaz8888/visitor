package clothing;

import java.util.*;

public final class InventoryProcessor {
    private final List<ClothingItem> items = new ArrayList<>();

    public void add(ClothingItem item) { items.add(item); }

    public void apply(ClothingVisitor visitor) {
        for (ClothingItem item : items) item.accept(visitor);
    }
}