import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Country {
    // Поля класса
    private String countryName;
    private String continent;
    private String population;
    private String capital;
    private String phoneCode;
    private List<City> cities = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public Country(){}

    public Country(
            String countryName,
            String continent,
            String population,
            String capital,
            String phoneCode){
        this.countryName = countryName;
        this.continent = continent;
        this.population = population;
        this.capital = capital;
        this.phoneCode = phoneCode;
    }

    // Метод для ввода данных с клавиатуры
    public void inputData() {
        System.out.print("Введите название страны:>");
        countryName = scanner.nextLine();
        System.out.print("Введите название континента:>");
        continent = scanner.nextLine();
        System.out.print("Введите количество жителей:>");
        population = scanner.nextLine();
        System.out.print("Введите название столицы:>");
        capital = scanner.nextLine();
        System.out.print("Введите телефонный код страны:>");
        phoneCode = scanner.nextLine();
        System.out.print("Введите количество городов:>");
        int cityCount = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < cityCount; i++) {
            System.out.println("Введите город №" + (i + 1) + ":");
            City city = new City();
            city.inputData();
            cities.add(city);
        }
    }

    // Метод для вывода данных на экран
    public void outputData() {
        System.out.println("Название страны: " + countryName);
        System.out.println("\tНазвание континента: " + continent);
        System.out.println("\tКоличество жителей: " + population);
        System.out.println("\tНазвание столицы: " + capital);
        System.out.println("\tТелефонный код города: " + phoneCode);
        System.out.print("\tГорода страны: ");
        for (City city : cities) {
            System.out.print(city.getTitle() + ", ");
        }
        System.out.println("\b\b"); // Убираем последнюю запятую и пробел
    }

    // Методы доступа (геттеры и сеттеры) к полям
    public String getCountryName() {
        return countryName;
    }
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
    public String getContinent() {
        return continent;
    }
    public void setContinent(String continent) {
        this.continent = continent;
    }
    public String getPopulation() {
        return population;
    }
    public void setPopulation(String population) {
        this.population = population;
    }
    public String getCapital() {
        return capital;
    }
    public void setCapital(String capital) {
        this.capital = capital;
    }
    public String getPhoneCode() {
        return phoneCode;
    }
    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }
    public List<City> getCities() {
        return cities;
    }
    public void setCities(List<City> cities) {
        this.cities = cities;
    }
}
