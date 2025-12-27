package com.tejas.jdbc.client;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Client {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/yourDB", "youAdminName",
				"yourPassword");
		Statement s = con.createStatement();
//		String query = "create table clientinfo(id int primary key , name varchar(30),city varchar(30),mail varchar(30)";
//		s.executeUpdate(query);

//		String query = "insert into clientinfo values(1,'Tejas','Pune','tejas@gmailcom')";
//		s.executeUpdate(query);

//		don't use the "" for passing and argument use ''

		String query = "select * from clientinfo";
		ResultSet rs = s.executeQuery(query);

		while (rs.next()) {
			System.out.println("Client ID : " + rs.getInt(1) + " , Name : " + rs.getString(2) + " , City :"
					+ rs.getString(3) + " , Mail :" + rs.getString(4));
		}
		s.close();

		PreparedStatement ps = con.prepareStatement("insert into clientinfo values(?,?,?,?)");
		ps.setInt(1, 6);// always provide unique id as it's been declared as Primary key .
		ps.setString(2, "madha ");
		ps.setString(3, "vanali");
		ps.setString(4, "madharani@gmail.com");
		ps.executeUpdate();

		System.out.println("Data successfully inserted to CientInfo table of client database....");
		ps.close();

		PreparedStatement ps1 = con.prepareStatement("select * from clientinfo where name = ?");
		ps1.setString(1, "madha ");
		ResultSet resultSet = ps1.executeQuery();
		while (resultSet.next()) {
			System.out.println("Client ID : " + resultSet.getInt(1) + " , Name : " + resultSet.getString(2)
					+ " , City :" + resultSet.getString(3) + " , Mail :" + resultSet.getString(4));
		}

		System.out.println("Data successfully inserted to CientInfo table of client database....");
		ps1.close();

	}
}
