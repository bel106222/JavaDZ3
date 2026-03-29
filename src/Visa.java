public class Visa {
    private String visaNumber;
    private String visaDate;
    private Country country;

    public Visa(String visaNumber, String visaDate, Country country) {
        this.visaNumber = visaNumber;
        this.visaDate = visaDate;
        this.country = country;
    }

    // Методы доступа (геттеры и сеттеры) к полям
    public String getVisaNumber() {
        return visaNumber;
    }
    public void setVisaNumber(String visaNumber) {
        this.visaNumber = visaNumber;
    }
    public String getVisaDate() {
        return visaDate;
    }
    public void setVisaDate(String visaDate) {
        this.visaDate = visaDate;
    }
    public Country getCountry() { return country; }
    public void setCountry(Country country) {
        this.country = country;
    }

    //переопределяем toString() для дочернего класса ForeignPassport
    @Override
    public String toString() {
        return "\n\t\tНомер: " + visaNumber +
                " Дата выдачи: " + visaDate +
                " Страна: " + country.getCountryName();
    }
}
