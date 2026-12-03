package OOP.Footballers;

public class Footballer {
    private final int id;
    private final String name;
    private final String surname;
    private final String position;
    private int goals;

    public Footballer(int id, String name, String surname, String position) { // конструктор
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.position = position;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    public String getPosition() {
        return position;
    }

    public int getGoals() {
        return goals;
    }

    public void scoreGoal() {
        goals++;
        System.out.println("⚽ ГОЛ! " + getFullName() + " (барлығы " + goals + ")");
    }

    // Method
    public void getInfo() {
        System.out.println("id = " + id + " | " + getFullName() + " | " + position + " | голдар: " + goals);
    }
}
