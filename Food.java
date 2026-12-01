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

    public String getName() {
        return name;
}

    public void setName(String name) {
        this.name = name;
}

    public double getCalories() {
     return calories;
}

    public void setCalories(double calories) {
        this.calories = calories;
}

    public double getProteinGrams() {
        return proteinGrams;
}

    public void setProteinGrams(double proteinGrams) {
        this.proteinGrams = proteinGrams;
}

    public double getFatGrams() {
        return fatGrams;
}

    public void setFatGrams(double fatGrams) {
        this.fatGrams = fatGrams;
}

    public double getCarbGrams() {
        return carbGrams;
}

    public void setCarbGrams(double carbGrams) {
        this.carbGrams = carbGrams;
}

    public double getPrice() {
        return price;
}

    public void setPrice(double price) {
        this.price = price;
}
    public boolean isCustom() {
        return isCustom;
}

    @Override
    public String toString() {
        return name + " | " + Math.round(calories) + " kcal | P: " + proteinGrams
                + "g | F: " + fatGrams + "g | C: " + carbGrams
                + "g | $" + String.format("%.2f", price);
    }
}