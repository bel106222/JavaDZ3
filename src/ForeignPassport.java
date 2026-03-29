import java.util.ArrayList;
import java.util.List;

public class ForeignPassport extends Passport{

    private List<Visa> visa = new ArrayList<>();

    public ForeignPassport(Human human,
                  String number,
                  String issued,
                  String dateIssue,
                  List<Visa> visa) {

        super(human, number, issued, dateIssue); //сначала заполняем поля родительского класса
        this.visa = visa;
    }

    //переопределяем toString() для дочернего класса ForeignPassport
    @Override
    public String toString() {
        return "Экземпляр класса ForeignPassport:" +
                "\n\tГражданин: " + human.fullName +
                "\n\tНомер паспорта: " + number +
                "\n\tКем выдан: " + issued +
                "\n\tДата выдачи: " + dateIssue +
                "\n\tВиза: " + visa.toString();
    }
}
