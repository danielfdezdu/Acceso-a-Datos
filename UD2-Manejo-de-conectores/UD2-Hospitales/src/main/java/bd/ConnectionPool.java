package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ConnectionPool implements AutoCloseable{
	private final BlockingQueue<Connection> pool;
	
	public ConnectionPool(String url, String user, String password, int size) throws SQLException {
		pool = new ArrayBlockingQueue<Connection>(size);
		
		for(int i = 0; i < size; i++)
			pool.offer(DriverManager.getConnection(url, user, password));
	}
	
	public Connection getConnection() throws InterruptedException {
		return pool.take();
	}
	
	public void releaseConnection(Connection con) {
		if (con != null)
			pool.offer(con);
	}

	@Override
	public void close() throws Exception {
		for (Connection con: pool)
			con.close();
	}
}





