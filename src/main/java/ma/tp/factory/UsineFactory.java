package ma.tp.factory;

import ma.tp.model.Usine;

public interface UsineFactory {

    Usine creerUsine(String... donnees);
}