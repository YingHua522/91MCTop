package me.rin.leaderboard.utils.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.Closeable;
import java.sql.Connection;
import java.sql.SQLException;

public class MySQLCore extends DataBaseCore {

    //Using Hikari aka. 光
    private String username;
    private String password;
    private String url;
    private HikariDataSource ds;

    public MySQLCore(String host, int port, String dbname, String username, String password) {
        url = ("jdbc:mysql://" + host + ":" + port + "/" + dbname+"?useSSL=false");
        this.username = username;
        this.password = password;

        //创建连接池参数
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);

        config.setPoolName("LeaderboardSQLPool");
        config.addDataSourceProperty("connectionTimeout", "3000");
        config.addDataSourceProperty("idleTimeout", "5000");
        config.addDataSourceProperty("maximumPoolSize", "10");

        try {
            ds = new HikariDataSource(config);//使用参数创建连接池
        }catch (Exception e){
            System.out.println(("无法连接 原因: " + e.getMessage()));
        }
    }

    @Override
    public Closeable getTotalConnection() {
        return ds;
    }

    @Override
    public boolean createTables(String tableName, KeyValue fields, String conditions)
            throws SQLException
    {
        String sql = "CREATE TABLE IF NOT EXISTS `" + tableName + "` ( "
                + fields.toCreateString()
                + (conditions == null ? ""
                : new StringBuilder(" , ").append(conditions).toString())
                + " ) ENGINE = MyISAM DEFAULT CHARSET=GBK;";
        return execute(sql);
    }

    @Override
    public Connection getConnection()
    {
        try
        {
            return ds.getConnection();
        }
        catch (Exception e)
        {
            System.out.println("数据库操作出错: " + e.getMessage());
            System.out.println("登录URL: " + url);
            System.out.println("登录账户: " + username);
            System.out.println("登录密码: " + password);
        }
        return null;
    }
}
