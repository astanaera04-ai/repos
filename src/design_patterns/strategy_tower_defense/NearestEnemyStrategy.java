package design_patterns.strategy_tower_defense;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestEnemyStrategy implements TargetingStrategy {

    @Override
    public Optional<Enemy> selectTarget(List<Enemy> enemiesInRange) {
        return enemiesInRange.stream()
                .min(Comparator.comparingDouble(Enemy::distanceToTurret));
    }
}
