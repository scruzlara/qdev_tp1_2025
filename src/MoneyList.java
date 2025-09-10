import java.util.*;

public class MoneyList {

    private List<Money> list;
    private List maListe;

    public MoneyList() {
        list= new ArrayList<Money>();
    }

    public List<Money> getList() {
        return list;
    }

    public void ajouterSomme (Money m) throws DeviseException {
        // A compléter
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MoneyList moneyList = (MoneyList) o;
        return Objects.equals(list, moneyList.list) && Objects.equals(maListe, moneyList.maListe);
    }

    @Override
    public int hashCode() {
        return Objects.hash(list, maListe);
    }
}
