package ma.moulayismail.dao.presentation;

import ma.moulayismail.dao.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PresentationSpringXML {
    public static void main(String[] args) {

        // 1. Démarrage de Spring en lisant le fichier de configuration XML
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // 2. Demander à Spring de nous donner l'objet (bean) ayant l'ID "metier"
        IMetier metier = (IMetier) context.getBean("metier");

        // 3. Appel de la méthode de calcul pour tester l'injection
        System.out.println("Résultat : " + metier.calcul());
    }
}