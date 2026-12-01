public class NewUser extends User {
    public NewUser(String name, int age, String sex, double weightLbs, double heightInches, String activityLevel) {
        super(name, age, sex, weightLbs, heightInches, activityLevel);
    }

    @Override
    protected double calculateTargetCalories() {
        return computeTDEE();
    }
}
