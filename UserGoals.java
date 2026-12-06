public class UserGoals extends User {
    protected String goal;
    protected double weeklyRateLbs;

    public UserGoals(String name, int age, String sex, double weightLbs, double heightInches,
                     String activityLevel, String goal, double weeklyRateLbs) {
        super(name, age, sex, weightLbs, heightInches, activityLevel);
        this.goal = goal.toUpperCase();
        this.weeklyRateLbs = weeklyRateLbs;
    }

    @Override
    protected double calculateTargetCalories() {
        double adjustment = (weeklyRateLbs * 3500.0) / 7.0;
        if (goal.equals("LOSE")) return computeTDEE() - adjustment;
        if (goal.equals("GAIN")) return computeTDEE() + adjustment;
        return computeTDEE();
    }
}