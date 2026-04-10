package ma.moulayismail.dao.metier;

import org.junit.Assert;
import org.junit.Test;

public class CalculTest {

    @Test
    public void testSomme() {
        Calcul calcul = new Calcul();
        double result = calcul.somme(5, 9);
        Assert.assertEquals(14, result, 0.001);
    }
}