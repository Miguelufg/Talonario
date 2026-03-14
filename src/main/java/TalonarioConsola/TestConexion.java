package TalonarioConsola;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.sql.Connection;

@Component
public class TestConexion implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        Connection con = dataSource.getConnection();
        System.out.println("Conexión exitosa a SQL Server");
        con.close();
    }
}