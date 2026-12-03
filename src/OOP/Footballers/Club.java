package OOP.Footballers;

import java.util.ArrayList;

public class Club {
    private final String state;
    private final String clubName;
    private final ArrayList<Footballer> footballers = new ArrayList<>();

    public Club(String clubName, String state) {
        this.clubName = clubName;
        this.state = state;
    }

    public String getClubName() {
        return clubName;
    }

    public void addFootballer(Footballer footballer) {
        footballers.add(footballer);
        System.out.println("✅ " + footballer.getFullName() + " → " + clubName);
    }

    public Footballer findById(int id) {
        for (Footballer f : footballers) {
            if (f.getId() == id) return f;
        }
        return null;
    }

    public boolean removeFootballer(int id) {
        Footballer f = findById(id);
        if (f == null) {
            System.out.println("❌ id = " + id + " ойыншы табылмады");
            return false;
        }
        footballers.remove(f);
        System.out.println("👋 " + f.getFullName() + " " + clubName + " клубынан кетті");
        return true;
    }

    // Бір клубтан екінші клубқа ойыншы сату
    public void transfer(int id, Club to) {
        Footballer f = findById(id);
        if (f != null && removeFootballer(id)) {
            to.addFootballer(f);
        }
    }

    public Footballer topScorer() {
        Footballer best = null;
        for (Footballer f : footballers) {
            if (best == null || f.getGoals() > best.getGoals()) best = f;
        }
        return best;
    }

    public void showSquad() {
        System.out.println("=== " + clubName + " (" + state + ") — " + footballers.size() + " ойыншы ===");
        for (Footballer f : footballers) {
            f.getInfo();
        }
    }
}
