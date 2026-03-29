public class Engineer extends Worker{
    private String specialization;
    public Engineer(String name, String specialization) {
        super(name);
        this.specialization = specialization;
    }
    @Override
    public void print() {
        System.out.println("Инженер: " + name);
        System.out.println("Специализация: " + specialization);
    }
}
