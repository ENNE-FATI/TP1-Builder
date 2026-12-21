package ma.tp.factory;

public class FactoryProvider {

    private static final UsineFactory MAROC =
            new MarocFactory();

    private static final UsineFactory SENEGAL =
            new SenegalFactory();

    public static UsineFactory maroc() {
        return MAROC;
    }

    public static UsineFactory senegal() {
        return SENEGAL;
    }
}