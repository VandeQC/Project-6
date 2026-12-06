public abstract class User {
    protected String name;
    protected int age;
    protected String sex;
    protected double weightLbs;
    protected double heightInches;
    protected String activityLevel;
    protected double budget;
    protected double consumedCalories;

    public User() {}

    public User(String name, int age, String sex, double weightLbs, double heightInches, String activityLevel) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.weightLbs = weightLbs;
        this.heightInches = heightInches;
        this.activityLevel = activityLevel;
    }

    protected double computeBMR() {
        double kg = weightLbs * 0.45359237;
        double cm = heightInches * 2.54;
        double bmr = 10 * kg + 6.25 * cm - 5 * age;
        if (sex.equals("F") || sex.equals("f")) {
            return bmr - 161;
        }
        return bmr + 5;
    }

    protected double computeTDEE() {
        double mult = 1.2;
        if (activityLevel.equals("LIGHT")) mult = 1.375;
        else if (activityLevel.equals("MODERATE")) mult = 1.55;
        else if (activityLevel.equals("ACTIVE")) mult = 1.725;
        else if (activityLevel.equals("VERY_ACTIVE")) mult = 1.9;
        return computeBMR() * mult;
    }

    protected double calculateTargetCalories() {
        return computeTDEE();
    }

    @Override
    public String toString() {
        return name + " | TDEE: " + Math.round(computeTDEE()) + " | Target: " + Math.round(calculateTargetCalories()) + " | Budget: $" + String.format("%.2f", budget);
    }
}