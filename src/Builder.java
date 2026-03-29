public class Builder extends Human {
    private String specialization; // например, "каменщик", "отделочник"
    //конструктор с параметрами
    public Builder(String fullName,
                   String birthDate,
                   String phone,
                   String city,
                   String country,
                   String address,
                   String specialization) {

        super(fullName, birthDate, phone, city, country, address); //сначала заполняем поля родительского класса
        this.specialization = specialization;
    }
    //геттер и сеттер
    public String getSpecialization() {

        return specialization;
    }
    public void setSpecialization(String specialization) {

        this.specialization = specialization;
    }
    //переопределяем toString() для дочернего класса Builder
    @Override
    public String toString() {
        return "Экземпляр класса Human:" +
                "\n\tФИО: " + fullName +
                "\n\tд/р: " + birthDate +
                "\n\tтел.: " + phone +
                "\n\tгород: " + city +
                "\n\tстрана: " + country +
                "\n\tадрес: " + address +
                "\n\tспециализация: " + specialization;
    }
}