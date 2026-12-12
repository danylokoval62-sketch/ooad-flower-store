package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Base decorator: keeps the wrapped item; subclasses add their own price and description. */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item is null");
        }
        this.item = item;
    }

    protected abstract double extraPrice();

    protected abstract String extraDescription();

    @Override
    public double getPrice() {
        return item.getPrice() + extraPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + extraDescription();
    }
}
