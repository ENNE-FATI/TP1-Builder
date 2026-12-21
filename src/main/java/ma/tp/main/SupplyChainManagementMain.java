package ma.tp.main;

import ma.tp.factory.FactoryProvider;
import ma.tp.model.Company;
import ma.tp.model.CompanyFactory;
import ma.tp.model.Usine;

public class SupplyChainManagementMain {

    public static void main(String[] args) {

        // Test 1 : Rapport de l'entreprise

        System.out.println(
                "\n Test 1 : Rapport de l'entreprise :"
        );

        Company company1 =
                CompanyFactory.creer("Fatima Zahra");

        // Création de l'usine du Maroc

        Usine usineMaroc =
                FactoryProvider.maroc().creerUsine(
                        "500", "50",
                        "300", "40",
                        "200", "30"
                );

        // Création de l'usine du Sénégal

        Usine usineSenegal =
                FactoryProvider.senegal().creerUsine(
                        "400", "35",
                        "250", "25"
                );

        // Ajout des usines à l'entreprise

        company1.ajouterUsine(usineMaroc);
        company1.ajouterUsine(usineSenegal);

        // Résultat attendu

        String expectedReport =
                "FatimaZahra:|M:<Me1:500-50,Me2:300-40,Me3:200-30>, "
                        + "S:<Se1:400-35,Se2:250-25>|";

        // Résultat obtenu

        String actualReport = company1.report();

        System.out.println(
                "Résultat attendu : " + expectedReport
        );

        System.out.println(
                "Résultat obtenu  : " + actualReport
        );

        System.out.println(
                "Test réussi ? "
                        + expectedReport.equals(actualReport)
        );


        // Test 2 : Capacité de production

        System.out.println(
                "\n Test 2 : Capacité de production:"
        );

        Company company2 =
                CompanyFactory.creer("Ahmed");

        company2.ajouterUsine(
                FactoryProvider.maroc().creerUsine(
                        "500", "50",
                        "300", "40",
                        "200", "30"
                )
        );

        company2.ajouterUsine(
                FactoryProvider.senegal().creerUsine(
                        "400", "35",
                        "250", "25"
                )
        );

        int expectedCapacity = 1650;

        int actualCapacity =
                company2.currentProductionCapacity();

        System.out.println(
                "Capacité attendue : " + expectedCapacity
        );

        System.out.println(
                "Capacité obtenue : " + actualCapacity
        );

        System.out.println(
                "Test réussi ? "
                        + (expectedCapacity == actualCapacity)
        );
    }
}