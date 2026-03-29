public class Array implements IShow{
    private int[] data;
    public Array(int[] data) {
        this.data = data;
    }
    @Override
    public void Print() {
        for (int value : data) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
    @Override
    public void Print(String info) {
        System.out.print(info + ": ");
        Print(); // Используем уже реализованный метод Print()
    }
}
