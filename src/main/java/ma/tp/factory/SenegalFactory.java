package ma.tp.factory;

import java.util.Arrays;

import ma.tp.model.Entrepot;
import ma.tp.model.EntrepotImpl;
import ma.tp.model.Usine;
import ma.tp.model.UsineImpl;

public class SenegalFactory implements UsineFactory {

    @Override
    public Usine creerUsine(String... donnees) {

        Entrepot e1 = new EntrepotImpl(
                "Se1",
                Integer.parseInt(donnees[0]),
                Integer.parseInt(donnees[1])
        );

        Entrepot e2 = new EntrepotImpl(
                "Se2",
                Integer.parseInt(donnees[2]),
                Integer.parseInt(donnees[3])
        );

        return new UsineImpl(
                "Senegal",
                "S",
                Arrays.asList(e1, e2)
        );
    }
}