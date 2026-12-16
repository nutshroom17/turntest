package items.item;

public record ItemDefinition(
    String id,
    String name,
    int price,
    int maxStack
) {
    public int price() {
        return Math.max(this.price, 0);
    }
}