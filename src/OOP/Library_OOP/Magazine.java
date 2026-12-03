package OOP.Library_OOP;

public class Magazine extends Item{
    private int issue;

    public Magazine(String title, String author, int issue) {
        super(title, author, false);
        this.issue = issue;
    }
    public int getissue(){
        return issue;
    }
    public void setIssue(int issue){
        this.issue = issue;
    }

    @Override
    public void getInfo(){
        System.out.println("Журнал: " + getTitle() + ", " + " Автор: " + getAuthor() + ", №" + getissue());
    }
    @Override
    public void read() {
        System.out.println("=== Оқу ===");
        System.out.println("Журнал  оқылуда: " + getTitle());
    }
}
