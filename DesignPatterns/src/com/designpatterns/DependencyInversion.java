package com.designpatterns;

/*
 *  Without Dependency Inversion
 * class MySQLDatabase {
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }
}
class DatabaseService {
    private MySQLDatabase database;

    public DatabaseService() {
        this.database = new MySQLDatabase();
    }

    public void fetchData() {
        database.connect();
        System.out.println("Fetching data from MySQL...");
    }
}*/


interface DatabaseConnection {
	void connect();
}

class MySQLDatabase implements DatabaseConnection {
	@Override
	public void connect() {
		System.out.println("Connecting to MySQL database...");
	}
}

class PostgreSQLDatabase implements DatabaseConnection {
	@Override
	public void connect() {
		System.out.println("Connecting to PostgreSQL database...");
	}
}

class DatabaseService {
	private DatabaseConnection database;

	// Dependency Injection via Constructor
	public DatabaseService(DatabaseConnection database) {
		this.database = database;
	}

	public void fetchData() {
		database.connect();
		System.out.println("Fetching data...");
	}
}

public class DependencyInversion {
	public static void main(String[] args) {
		DatabaseService mysqlService = new DatabaseService(new MySQLDatabase());
		mysqlService.fetchData();

		DatabaseService postgresService = new DatabaseService(new PostgreSQLDatabase());
		postgresService.fetchData();
	}
}

