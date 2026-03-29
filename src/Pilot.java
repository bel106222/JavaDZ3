public class Pilot extends Human{
    private String aviation; // например, "гражданская", "ВКС"
    //конструктор с параметрами
    public Pilot(String fullName,
                  String birthDate,
                  String phone,
                  String city,
                  String country,
                  String address,
                  String aviation) {

        super(fullName, birthDate, phone, city, country, address); //сначала заполняем поля родительского класса
        this.aviation = aviation;
    }
    //геттер и сеттер
    public String getAviation() {

        return aviation;
    }
    public void setAviation(String aviation) {

        this.aviation = aviation;
    }
    //переопределяем toString() для дочернего класса Pilot
    @Override
    public String toString() {
        return "Экземпляр класса Human:" +
                "\n\tФИО: " + fullName +
                "\n\tд/р: " + birthDate +
                "\n\tтел.: " + phone +
                "\n\tгород: " + city +
                "\n\tстрана: " + country +
                "\n\tадрес: " + address +
                "\n\tпринадлежность: " + aviation;
    }
}
