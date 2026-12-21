package ma.tp.model;

import java.util.List;

public interface Usine {

    String rapport();

    int capaciteTotale();

    List<Entrepot> getEntrepots();
}