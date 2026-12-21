package ma.tp.model;

public class EntrepotImpl implements Entrepot {

    private String nom;
    private int stock;
    private int employes;

    public EntrepotImpl(String nom, int stock, int employes) {
        this.nom = nom;
        this.stock = stock;
        this.employes = employes;
    }

    @Override
    public String rapport() {
        return nom + ":" + stock + "-" + employes;
    }

    @Override
    public int getStock() {
        return stock;
    }

    @Override
    public int getEmployes() {
        return employes;
    }
}