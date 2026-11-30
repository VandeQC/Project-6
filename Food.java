public class Food {
    protected String name;
    protected double calories;
    protected double proteinGrams;
    protected double fatGrams;
    protected double carbGrams;
    protected double price;
    protected boolean isCustom;

    public Food(String name, double calories, double proteinGrams, double fatGrams, double carbGrams, double price, boolean isCustom) {
        this.name = name;
        this.calories = calories;
        this.proteinGrams = proteinGrams;
        this.fatGrams = fatGrams;
        this.carbGrams = carbGrams;
        this.price = price;
        this.isCustom = isCustom;
    }

    @Override
    public String toString() {
        return name + " | " + Math.round(calories) + " kcal | P: " + proteinGrams
                + "g | F: " + fatGrams + "g | C: " + carbGrams
                + "g | $" + String.format("%.2f", price);
    }
}