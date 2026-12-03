package OOP.Footballers;

public class Main {
    public static void main(String[] args) {
        Club kairat = new Club("Kairat", "kaz");
        Club astana = new Club("Astana", "kaz");

        Footballer f1 = new Footballer(1, "Bek", "Orazbek", "Шабуылшы");
        Footballer f2 = new Footballer(2, "Beko", "Urazbek", "Жартылай қорғаушы");
        Footballer f3 = new Footballer(3, "Arman", "Seitov", "Қақпашы");

        kairat.addFootballer(f1);
        kairat.addFootballer(f2);
        kairat.addFootballer(f3);
        System.out.println();

        f1.scoreGoal();
        f1.scoreGoal();
        f2.scoreGoal();
        System.out.println();

        kairat.showSquad();
        System.out.println("🏆 Үздік бомбардир: " + kairat.topScorer().getFullName());
        System.out.println();

        kairat.transfer(2, astana);
        kairat.removeFootballer(10);
        System.out.println();

        kairat.showSquad();
        astana.showSquad();
    }
}
