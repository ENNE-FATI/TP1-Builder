package ma.tp.factory;

import java.util.Arrays;

import ma.tp.model.Entrepot;
import ma.tp.model.EntrepotImpl;
import ma.tp.model.Usine;
import ma.tp.model.UsineImpl;

public class MarocFactory implements UsineFactory {

    @Override
    public Usine creerUsine(String... donnees) {

        Entrepot e1 = new EntrepotImpl(
                "Me1",
                Integer.parseInt(donnees[0]),
                Integer.parseInt(donnees[1])
        );

        Entrepot e2 = new EntrepotImpl(
                "Me2",
                Integer.parseInt(donnees[2]),
                Integer.parseInt(donnees[3])
        );

        Entrepot e3 = new EntrepotImpl(
                "Me3",
                Integer.parseInt(donnees[4]),
                Integer.parseInt(donnees[5])
        );

        return new UsineImpl(
                "Maroc",
                "M",
                Arrays.asList(e1, e2, e3)
        );
    }
}