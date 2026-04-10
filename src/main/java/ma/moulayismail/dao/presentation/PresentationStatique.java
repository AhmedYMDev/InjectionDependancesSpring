package ma.moulayismail.dao.presentation;

import ma.moulayismail.dao.dao.DaoImplementation;
import ma.moulayismail.dao.metier.MetierImplementation;

public class PresentationStatique {
    public static void main(String[] args) {
        DaoImplementation dao = new DaoImplementation();
        MetierImplementation metier = new MetierImplementation();

        metier.setDao(dao);

        System.out.println("Résultat = " + metier.calcul());
    }
}