package jdbc;

import util.ConnectionInfo;
import util.ConfigUtil;
import util.ConnectionPoolFactory;
import util.FileUtil;

import javax.sql.DataSource;
import java.sql.*;

public class Main {

    public static void main(String[] args) throws Exception {

//        insertPerson();
//        findPersons();

        DataSource pool = new ConnectionPoolFactory().createConnectionPool();

        PersonDao personDao = new PersonDao(pool);

//        System.out.println(personDao.findPersonById(1L));
//        createSchema();

//        Person nate = personDao.insertPerson(new Person(null, "Nate", 22));
//
//        System.out.println(nate);

        personDao.findPersons();
    }

//    private static void insertPerson() throws SQLException {
//        ConnectionInfo connectionInfo = ConfigUtil.readConnectionInfo();
//
//        Connection conn = DriverManager.getConnection(
//                connectionInfo.url(),
//                connectionInfo.user(),
//                connectionInfo.pass());
//
//        try (conn; Statement stmt = conn.createStatement()) {
//
//            stmt.executeUpdate(
//                    "insert into person (name, age) values ('Nate', 22)");
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

//    private static List<Person> findPersons() throws SQLException {
//        ConnectionInfo connectionInfo = ConfigUtil.readConnectionInfo();
//
//        Connection conn = DriverManager.getConnection(
//                connectionInfo.url(),
//                connectionInfo.user(),
//                connectionInfo.pass());
//
//        try (conn; Statement stmt = conn.createStatement()) {
//
//            ResultSet rset = stmt.executeQuery("SELECT id, name, age FROM person");
//
//            List<Person> people = new ArrayList<>();
//
//            while (rset.next()) {
//                System.out.println(
//                        rset.getLong("id")
//                                + ", "
//                                + rset.getString("name")
//                                + ", "
//                                + rset.getInt("age"));
//
//                Person  person = new Person(
//                        rset.getLong("id"),
//                        rset.getString("name"),
//                        rset.getInt("age"));
//                people.add(person);
//            }
//
//            System.out.println(people);
//
//            return people;
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

    private static void createSchema() throws SQLException {
        ConnectionInfo connectionInfo = ConfigUtil.readConnectionInfo();

        Connection conn = DriverManager.getConnection(
                connectionInfo.url(),
                connectionInfo.user(),
                connectionInfo.pass());

        try (conn; Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(
                    FileUtil.readFileFromClasspath("schema.sql"));

            stmt.executeUpdate(
                    FileUtil.readFileFromClasspath("data.sql"));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
