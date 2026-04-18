package Demo;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Blob;
import java.sql.Connection;
public class My_jdbc {
		static Connection getConnection() throws SQLException, FileNotFoundException {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_demo", "root", "1234");
		}
		static void create() throws Exception {
			try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "1234");
				        Statement st = con.createStatement()) {
				st.executeUpdate("create database if not exists jdbc_demo");
				st.executeUpdate("USE jdbc_demo");
				String table = "create table if not exists employee ("+"id int primary key, "+"name varchar(50),"+"city varchar(50),"+ "image longblob)";
				st.executeUpdate(table);
				System.out.println("done");
			}
		}
		static void insert() throws SQLException, FileNotFoundException, IOException  {
			String query = "insert into employee (id, name, city, image) values (?,?,?,?)";
			try (Connection con = getConnection();
	    	PreparedStatement ps = con.prepareStatement(query);
	        FileInputStream fis = new FileInputStream("C:\\Users\\user\\Downloads\\visualize-image.jpg")) {
				con.setAutoCommit(false);
				try {
				ps.setInt(1, 2);
				ps.setString(2, "sakib");
				ps.setString(3, "UP");
				ps.setBinaryStream(4, fis);
				ps.executeUpdate();
				con.commit();
				System.out.println("inserted");
				}
				catch(Exception e)
				{
					con.rollback();
					System.out.println("failure");
					e.printStackTrace();
				}
			}	
		}
		static void fetch() throws SQLException, FileNotFoundException{
			String query = "select*from employee";
			try (Connection con = getConnection();
		    PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery()) {
				System.out.println("id    |    name    |    city");
				while (rs.next()) {
					System.out.println(
					    rs.getInt("id") + "    |    " +
					    rs.getString("name") + "    |    " +
					    rs.getString("city") + "    |    "
					);
				}
			}
		}
		static void update() throws SQLException, FileNotFoundException {
			String query = "update employee set city=? where name=?";
			try (Connection con = getConnection();
		    PreparedStatement ps = con.prepareStatement(query)) {
				ps.setString(1, "mumbai");
				ps.setString(2, "adnan");
				ps.executeUpdate();
				System.out.println("updated");
			}
		}
		static void delete() throws SQLException, FileNotFoundException {
			String query = "delete from employee where id=?";
			try (Connection con = getConnection();
		    PreparedStatement ps = con.prepareStatement(query)) {
				ps.setInt(1, 1);
				ps.executeUpdate();
				System.out.println("deleted");
			}
		}
		public static void main(String[] args) throws Exception{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			while (true) {
				System.out.println("\n.CREATE  2.INSERT  3.FETCH  4.UPDATE  5.DELETE  6.EXIT");
				int choice = Integer.parseInt(br.readLine());
				switch (choice) {
				case 1 -> create();
				case 2 -> insert();
				case 3 -> fetch();
				case 4 -> update();
				case 5 -> delete();
				case 6 -> {
						System.out.println("Exit");
						System.exit(0);
					}
					default -> System.out.println("invalid choic");
				}
			}
		}
	}