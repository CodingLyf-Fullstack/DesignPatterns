package com.designpatterns;

/** Target */
interface DatabaseClient {
    void connect(String url, String user, String pass);
    void execute(String sql);
}
/** Adaptee */
class OracleDB {
    void openConnection(String url, String user, String pass) {
    	System.out.println("Oracle DB Connection");
    }
    void runQuery(String sql) { 
    	System.out.println("Oracle DB Run Query");
    }
}

class PostgresDB {
    void startSession(String url, String user, String pass) { 
    	System.out.println("Postgres DB Connection");
    }
    void executeSql(String sql) {
    	System.out.println("Postgres DB Query");
    }
}

/** Adaptor */
class OracleAdapter implements DatabaseClient {

    private OracleDB oracle;

    public OracleAdapter(OracleDB oracle) {
		this.oracle = oracle;
	}

	public void connect(String url, String user, String pass) {
        oracle.openConnection(url, user, pass);
    }

    public void execute(String sql) {
        oracle.runQuery(sql);
    }
}
class PostgresAdapter implements DatabaseClient {

    private PostgresDB postgres;

    public PostgresAdapter(PostgresDB postgres) {
		this.postgres = postgres;
	}

    public void connect(String url, String user, String pass) {
        postgres.startSession(url, user, pass);
    }

    public void execute(String sql) {
        postgres.executeSql(sql);
    }
}


public class AdapterPattern_DBConnection {

	public static void main(String[] args) {
		
		DatabaseClient client = new OracleAdapter(new OracleDB());
        client.connect("oracle-url", "admin", "1234");
        client.execute("select * from employee");

        DatabaseClient pgClient = new PostgresAdapter(new PostgresDB());
        pgClient.connect("pg-url", "root", "pass");
        pgClient.execute("select * from employee");
	}
}
