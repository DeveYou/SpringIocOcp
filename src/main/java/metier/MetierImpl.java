package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metier") // bean spring with id "metier"
public class MetierImpl implements IMetier {

    // dependency injection (dao)
    @Autowired
    private IDao dao; // by default Spring injects the first bean it finds of type IDao

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }

    // dependency injection via setter
    public void setDao(IDao dao) {
        this.dao = dao;
    }

    private void init(){
        System.out.println("[TRACE] DAO injected = " + dao.getClass().getSimpleName());
    }
}
