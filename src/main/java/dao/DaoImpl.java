package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("dao1") // bean spring with id "dao"
@Profile("prod") // This bean will be used when the "prod" profile is active
public class DaoImpl implements IDao{
    @Override
    public double getValue() {
        System.out.println("Getting value for production");
        return 100.0;
    }
}
