package items.item;

public record ItemDefinition(
    String id,
    String name,
    int price,
    int maxStack
) {
    public ItemDefinition {
        if(id == null || id.equals("") || name == null || name.equals("") || price < 0 || maxStack <= 0) {
            throw new IllegalArgumentException("Invalid item: " + this.id());
        }
    }
}