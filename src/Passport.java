public class Passport {
    // Поля класса
    protected Human human;
    protected String number;
    protected String issued;
    protected String dateIssue;

    // Конструктор по умолчанию
    public Passport() {
    }

    // Конструктор с параметрами
    public Passport(Human human, String number, String issued, String dateIssue) {
        this.human = human;
        this.number = number;
        this.issued = issued;
        this.dateIssue = dateIssue;
    }

    // Методы доступа (геттеры и сеттеры) к полям
    public Human getHuman() {
        return human;
    }
    public void setHuman(Human human) {
        this.human = human;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public String getIssued() {
        return issued;
    }
    public void setIssued(String issued) {
        this.issued = issued;
    }
    public String getDateIssue() {
        return dateIssue;
    }
    public void setDateIssue(String dateIssue) {
        this.dateIssue = dateIssue;
    }
}
