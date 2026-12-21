package ma.tp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Company {

    private String ceo;
    private List<Usine> usines;

    public Company(String ceo) {
        this.ceo = ceo;
        this.usines = new ArrayList<>();
    }

    public void ajouterUsine(Usine usine) {
        usines.add(usine);
    }

    public String report() {

        String nomCeo = ceo.replace(" ", "");

        String resultat = nomCeo + ":|";

        resultat += usines.stream()
                .map(Usine::rapport)
                .collect(Collectors.joining(", "));

        resultat += "|";

        return resultat;
    }

    public int currentProductionCapacity() {

        return usines.stream()
                .mapToInt(Usine::capaciteTotale)
                .sum();
    }
}