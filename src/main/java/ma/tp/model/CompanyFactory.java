package ma.tp.model;

public class CompanyFactory {

    public static Company creer(String ceo) {
        return new Company(ceo);
    }
}