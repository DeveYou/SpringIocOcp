package dao;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Primary
@Component("dao2") // bean spring with id "dao2"
@Profile("dev") // This bean will be used when the "dev" profile is active
public class DaoImpl2 implements IDao{
    @Override
    public double getValue() {
        System.out.println("Getting value for development");
        return 150.0;
    }
}
