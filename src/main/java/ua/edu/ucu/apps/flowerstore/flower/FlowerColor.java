package ua.edu.ucu.apps.flowerstore.flower;

/** Flower colours; an enum only allows valid values, a String setter would let anything through. */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
