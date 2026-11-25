package br.com.bigois.jpa.dbconnection.factory;

import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@RequiredArgsConstructor
public class DBConnectionFactory {
	private final String host;
	private final String port;
	private final String database;
	private final String user;
	private final String password;

	private Connection connection;

	// Creates a new connection if it doesn't exist or is closed, otherwise returns the existing connection
	public Connection getConnection() throws SQLException {
		if (connection == null || connection.isClosed()) {
			connection = createConnection();
		}
		return connection;
	}

	private Connection createConnection() throws SQLException {
		String url = "jdbc:mysql://" + host + ":" + port + "/" + database;
		return DriverManager.getConnection(url, user, password);
	}
}
