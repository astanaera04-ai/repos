package design_patterns.builder_workout_plans;

public class BeginnerWorkoutPlanBuilder extends AbstractWorkoutPlanBuilder {
    @Override
    public WorkoutPlan build() {
        validateState();
        return new BeginnerWorkoutPlan(goal, warmUp, cardio, strengthTraining, durationInMinutes);
    }
}