package ma.moulayismail.dao.dao;

import org.springframework.stereotype.Component;

@Component("dao")
public class DaoImplementation implements IDao {
    @Override
    public double getData() {
        return Math.random() * 40;
    }
}