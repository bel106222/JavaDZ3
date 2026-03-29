public class President extends Worker {
    private String company;
    public President(String name, String company) {
        super(name);
        this.company = company;
    }
    @Override
    public void print() {
        System.out.println("Президент: " + name);
        System.out.println("Компания: " + company);
    }
}
