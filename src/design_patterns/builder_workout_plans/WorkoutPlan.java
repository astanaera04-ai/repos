package design_patterns.builder_workout_plans;

public interface WorkoutPlan {
    String getGoal();
    String getWarmUp();
    String getCardio();
    String getStrengthTraining();
    int getDurationInMinutes();
    String printSummary();
}