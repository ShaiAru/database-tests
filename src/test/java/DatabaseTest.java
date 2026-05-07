import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import static org.junit.Assert.assertEquals;


public class DatabaseTest {
    Connection connection;
    @Before
    public void setUp() throws Exception{
        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "shaishai";
        connection = DriverManager.getConnection(url,username, password);

    }
    @After
    public void tearDown() throws Exception{
        if(connection != null){
            connection.close();
        }

    }

    @Test
    public void testTotalUserCount()throws Exception{

        //creates an object that can send SQL queries to the database
        Statement statement = connection.createStatement();

        //sends the SQL query and returns the results
        ResultSet result = statement.executeQuery("SELECT COUNT(*) FROM users");

        //moves to the first row of results (like pressing play on a cursor)
        result.next();

        //gets the first column value as an integer
        int count = result.getInt(1);

        //gets the first column value as an integer
        assertEquals(3, count);
    }

    @Test
    public void verify2activeUsers() throws Exception {

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) FROM users WHERE status = 'active'");
        resultSet.next();
        int activeUsers = resultSet.getInt(1);
        assertEquals(2,activeUsers);

    }

    @Test
    public void johnDoeTest () throws Exception{
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT name FROM users WHERE id = 1");
        resultSet.next();
        String johnDoe = resultSet.getString("name");
        assertEquals("John Doe",johnDoe);
    }

    @Test
    public void bobJohnsonTest () throws Exception{
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT name FROM users WHERE status ='inactive'");
        resultSet.next();
        String bobJohnson = resultSet.getString("name");
        assertEquals("Bob Johnson",bobJohnson);
    }

}
