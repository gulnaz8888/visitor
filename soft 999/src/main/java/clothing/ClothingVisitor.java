package clothing;

public interface ClothingVisitor {
    void visit(Shirt shirt);
    void visit(Pants pants);
    void visit(Shoes shoes);
}