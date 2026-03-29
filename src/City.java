import java.util.Scanner;

public class City {
    // Поля класса
    private String title;
    private String region;
    private String country;
    private String population;
    private String postalCode ;
    private String phoneCode ;
    private static final Scanner scanner = new Scanner(System.in);

    public City(){}

    public City(
            String title,
            String region,
            String country,
            String population,
            String postalCode,
            String phoneCode){
        this.title = title;
        this.region = region;
        this.country = country;
        this.population = population;
        this.postalCode = postalCode;
        this.phoneCode = phoneCode;
    }

    // Метод для ввода данных с клавиатуры
    public void inputData() {
        System.out.print("Введите название города:>");
        title = scanner.nextLine();
        System.out.print("Введите название региона:>");
        region = scanner.nextLine();
        System.out.print("Введите название страны:>");
        country = scanner.nextLine();
        System.out.print("Введите количество жителей:>");
        population = scanner.nextLine();
        System.out.print("Введите почтовый индекс:>");
        postalCode = scanner.nextLine();
        System.out.print("Введите телефонный код города:>");
        phoneCode = scanner.nextLine();
    }

    // Метод для вывода данных на экран
    public void outputData() {
        System.out.println("Название города: " + title);
        System.out.println("\tНазвание региона: " + region);
        System.out.println("\tНазвание страны: " + country);
        System.out.println("\tКоличество жителей: " + population);
        System.out.println("\tПочтовый индекс: " + postalCode);
        System.out.println("\tТелефонный код города: " + phoneCode);
    }

    // Методы доступа (геттеры и сеттеры) к полям
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getRegion() {
        return region;
    }
    public void setRegion(String region) {
        this.region = region;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public String getPopulation() {
        return population;
    }
    public void setPopulation(String population) {
        this.population = population;
    }
    public String getPostalCode() {
        return postalCode;
    }
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
    public String getPhoneCode() {
        return phoneCode;
    }
    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

}
