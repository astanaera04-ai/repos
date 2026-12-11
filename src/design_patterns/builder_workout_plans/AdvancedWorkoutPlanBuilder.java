package design_patterns.builder_workout_plans;

public class AdvancedWorkoutPlanBuilder extends AbstractWorkoutPlanBuilder {
    @Override
    public WorkoutPlan build() {
        validateState();
        return new AdvancedWorkoutPlan(goal, warmUp, cardio, strengthTraining, durationInMinutes);
    }
}