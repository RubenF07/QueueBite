package model;

public class OrderItem {
    private final String name;
    private final int quantity;

    public OrderItem(String name, int quantity) {
        validateName(name);
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity has to be at least 1");
        }
        this.name = name.trim();
        this.quantity = quantity;
    }

    /**
     * Checks the name rules on their own, so a caller can reject a bad name
     * before asking for a quantity.
     *
     * @param name the item name to check
     * @throws IllegalArgumentException if name is null, blank, or has no letter
     */
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name can't be blank");
        }
        if (!name.codePoints().anyMatch(Character::isLetter)) {
            throw new IllegalArgumentException(
                "Item name needs at least one letter");
        }
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
}
