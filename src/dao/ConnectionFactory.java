package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	
	public Connection getConnection() {
		try {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/bdjavamvc","root","");
		} catch (SQLException e) {			
			throw new RuntimeException();
		}		
	}
}

/*
create table tbCliente(
	idCli int primary key AUTO_INCREMENT
    ,nomeCli varchar(40)
    ,idadeCli int
    ,cpfCli varchar(40)
);
*/