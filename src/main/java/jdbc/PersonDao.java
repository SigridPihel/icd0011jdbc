package jdbc;

import util.ConfigUtil;
import util.ConnectionInfo;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDao {

    private DataSource dataSource;

    public PersonDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Person insertPerson(Person person) {

        String sql = "insert into person (name, age) values (?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[] {"id"})) {

            ps.setString(1, person.getName());
            ps.setInt(2, person.getAge());

            ps.executeUpdate();

            ResultSet rset = ps.getGeneratedKeys();

            if(!rset.next()) {
                throw new RuntimeException("unexpected error!");
            }

            return  new Person(
                        rset.getLong("id"),
                        person.getName(),
                        person.getAge());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Person findPersonById(Long id) {

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                        "SELECT id, name, age FROM person where id = ?")) {


            ps.setLong(1, id);

            ResultSet rset = ps.executeQuery();


            if (rset.next()) {

                return  new Person(
                        rset.getLong("id"),
                        rset.getString("name"),
                        rset.getInt("age"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Person> findPersons( ) {

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {

            ResultSet rset = stmt.executeQuery("SELECT id, name, age FROM person");

            List<Person> people = new ArrayList<>();

            while (rset.next()) {
                System.out.println(
                        rset.getLong("id")
                                + ", "
                                + rset.getString("name")
                                + ", "
                                + rset.getInt("age"));

                Person  person = new Person(
                        rset.getLong("id"),
                        rset.getString("name"),
                        rset.getInt("age"));
                people.add(person);
            }

//            System.out.println(people);

            return people;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
