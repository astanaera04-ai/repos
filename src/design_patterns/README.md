# Design patterns

One small project per GoF design pattern. Each folder has a `Main` that shows the pattern in action.

| Pattern | Folder | Idea |
|---|---|---|
| Builder | [builder_weight_loss_plan](builder_weight_loss_plan) | First version: a director builds weight-loss and muscle-gain workout plans with a fluent builder |
| Builder | [builder_workout_plans](builder_workout_plans) | Full version: an abstract builder with beginner and advanced builders and plans |
| Factory Method + Abstract Factory | [factory_hero_equipment](factory_hero_equipment) | Factory Method creates single weapons; Abstract Factory creates matching Elf or Orc equipment sets |
| Template Method | [template_method_payments](template_method_payments) | Stripe, PayPal and crypto gateways share the payment steps and override only how they charge |
| Facade | [facade_flight_booking](facade_flight_booking) | One `FlightBookingFacade` hides pricing, seats, payment, loyalty points, tickets and notifications |
| Strategy | [strategy_tower_defense](strategy_tower_defense) | A turret switches between targeting strategies at runtime |
| Visitor | [visitor_space_station](visitor_space_station) | Power, crew, cost and safety reports over space-station modules without changing their classes ([details](visitor_space_station/README.md)) |

Run any of them from the repository root, for example:

```bash
javac -d out -sourcepath src src/design_patterns/facade_flight_booking/*.java
java -cp out design_patterns.facade_flight_booking.Main
```
