package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

public class BasketDecorator extends ItemDecorator {
    public BasketDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return 4;
    }

    @Override
    protected String extraDescription() {
        return "in a basket";
    }
}
