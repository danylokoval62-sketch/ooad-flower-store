package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

public class RibbonDecorator extends ItemDecorator {
    public RibbonDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return 40;
    }

    @Override
    protected String extraDescription() {
        return "with a ribbon";
    }
}
