public class Sailor extends Human {
    private String fleet; // например, "Черноморский", "Балтийский"
    //конструктор с параметрами
    public Sailor(String fullName,
                   String birthDate,
                   String phone,
                   String city,
                   String country,
                   String address,
                   String fleet) {

        super(fullName, birthDate, phone, city, country, address); //сначала заполняем поля родительского класса
        this.fleet = fleet;
    }
    //геттер и сеттер
    public String getFleet() {

        return fleet;
    }
    public void setFleet(String fleet) {

        this.fleet = fleet;
    }
    //переопределяем toString() для дочернего класса Sailor
    @Override
    public String toString() {
        return "Экземпляр класса Human:" +
                "\n\tФИО: " + fullName +
                "\n\tд/р: " + birthDate +
                "\n\tтел.: " + phone +
                "\n\tгород: " + city +
                "\n\tстрана: " + country +
                "\n\tадрес: " + address +
                "\n\tфлот: " + fleet;
    }
}
