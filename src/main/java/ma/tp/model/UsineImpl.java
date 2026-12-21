package ma.tp.model;

import java.util.List;
import java.util.stream.Collectors;

public class UsineImpl implements Usine {

    private String pays;
    private String code;
    private List<Entrepot> entrepots;

    public UsineImpl(
            String pays,
            String code,
            List<Entrepot> entrepots) {

        this.pays = pays;
        this.code = code;
        this.entrepots = entrepots;
    }

    @Override
    public String rapport() {

        String resultat = code + ":<";

        resultat += entrepots.stream()
                .map(Entrepot::rapport)
                .collect(Collectors.joining(","));

        resultat += ">";

        return resultat;
    }

    @Override
    public int capaciteTotale() {

        return entrepots.stream()
                .mapToInt(Entrepot::getStock)
                .sum();
    }

    @Override
    public List<Entrepot> getEntrepots() {
        return entrepots;
    }
}