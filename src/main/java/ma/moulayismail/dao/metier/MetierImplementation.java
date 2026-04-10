package ma.moulayismail.dao.metier;

import ma.moulayismail.dao.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("metier")
public class MetierImplementation implements IMetier {
    @Autowired
    private IDao dao;

    @Override
    public double calcul() {
        double temp = dao.getData();
        return temp * 540 / Math.cos(Math.PI);
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}