public class Security extends Worker{
    private String post;
    public Security(String name, String post) {
        super(name);
        this.post = post;
    }
    @Override
    public void print() {
        System.out.println("Охранник: " + name);
        System.out.println("Пост: " + post);
    }
}
