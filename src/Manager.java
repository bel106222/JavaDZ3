public class Manager extends Worker{
    private String department;
    public Manager(String name, String department) {
        super(name);
        this.department = department;
    }
    @Override
    public void print() {
        System.out.println("Менеджер: " + name);
        System.out.println("Отдел: " + department);
    }
}
