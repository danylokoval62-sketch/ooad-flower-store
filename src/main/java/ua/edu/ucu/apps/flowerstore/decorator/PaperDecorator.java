package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

public class PaperDecorator extends ItemDecorator {
    public PaperDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return 13;
    }

    @Override
    protected String extraDescription() {
        return "wrapped in paper";
    }
}
