import java.util.Scanner;

public class Human {
    // Поля класса
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;
    private static final Scanner scanner = new Scanner(System.in);

    // Метод для ввода данных с клавиатуры
    public void inputData() {
        System.out.print("Введите ФИО:>");
        fullName = scanner.nextLine();
        System.out.print("Введите дату рождения:>");
        birthDate = scanner.nextLine();
        System.out.print("Введите контактный телефон:>");
        phone = scanner.nextLine();
        System.out.print("Введите город:>");
        city = scanner.nextLine();
        System.out.print("Введите страну:>");
        country = scanner.nextLine();
        System.out.print("Введите домашний адрес:>");
        address = scanner.nextLine();
    }

    // Метод для вывода данных на экран
    public void outputData() {
        System.out.println("ФИО: " + fullName);
        System.out.println("\tДата рождения: " + birthDate);
        System.out.println("\tТелефон: " + phone);
        System.out.println("\tГород: " + city);
        System.out.println("\tСтрана: " + country);
        System.out.println("\tАдрес: " + address);
    }

    // Методы доступа (геттеры и сеттеры) к полям
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

}
