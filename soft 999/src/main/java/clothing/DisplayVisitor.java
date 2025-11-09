package clothing;

public final class DisplayVisitor implements ClothingVisitor {
    @Override
    public void visit(Shirt shirt) {
        System.out.printf("Shirt [%s] %s - size %s - $%.2f%n",
                shirt.id(), shirt.brand(), shirt.size(), shirt.price());
    }

    @Override
    public void visit(Pants pants) {
        System.out.printf("Pants [%s] %s - waist %d - $%.2f%n",
                pants.id(), pants.brand(), pants.waist(), pants.price());
    }

    @Override
    public void visit(Shoes shoes) {
        System.out.printf("Shoes [%s] %s - size %d - $%.2f%n",
                shoes.id(), shoes.brand(), shoes.size(), shoes.price());
    }
}