package me.rin.leaderboard.utils.database;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DataBase {
    private final DataBaseCore dataBaseCore;

    public DataBase(DataBaseCore core) {
        dataBaseCore = core;
    }

    public static DataBase create(String ip, int port, String table, String user, String password) {
        return new DataBase(new MySQLCore(ip, port, table, user, password));
    }

    public boolean close() {
        try {
            dataBaseCore.getTotalConnection().close();
            return true;
        } catch (Exception e) {
        }
        return false;
    }

    public boolean createTables(String tableName, KeyValue fields, String Conditions) {
        try {
            dataBaseCore.createTables(tableName, fields, Conditions);
            return isTableExists(tableName);
        } catch (Exception e) {
            sqlerr("创建数据表 " + tableName + " 异常(内部方法)...", e);
        }
        return false;
    }

    public int dbDelete(String tableName, KeyValue fields) {
        String sql = "DELETE FROM `" + tableName + "` WHERE " + fields.toWhereString();
        try {
            return dataBaseCore.executeUpdate(sql);
        } catch (Exception e) {
            sqlerr(sql, e);
        }
        return 0;
    }

    public boolean dbExist(String tableName, KeyValue fields) {
        String sql = "SELECT * FROM " + tableName + " WHERE " + fields.toWhereString();
        try {
            DataBaseCore.Group<DataBaseCore.Group<Connection, Statement>, ResultSet> group = dataBaseCore.executeQuery(sql);
            boolean next = group.getB().next();
            group.getB().close();
            group.getA().getB().close();
            group.getA().getA().close();
            return next;
        } catch (Exception e) {
            sqlerr(sql, e);
        }
        return false;
    }

    public int dbInsert(String tabName, KeyValue fields) {
        String sql = "INSERT INTO `" + tabName + "` " + fields.toInsertString();
        try {
            return dataBaseCore.executeUpdate(sql);
        } catch (Exception e) {
            sqlerr(sql, e);
        }
        return 0;
    }

    public List<KeyValue> dbSelect(String tableName, KeyValue fields, KeyValue selCondition) {
        String sql = "SELECT " + fields.toKeys() + " FROM `" + tableName + "`"
                + (selCondition == null ? ""
                : new StringBuilder().append(" WHERE ")
                .append(selCondition.toWhereString()).toString());
        List<KeyValue> kvlist = new ArrayList<>();
        try {
            DataBaseCore.Group<DataBaseCore.Group<Connection, Statement>, ResultSet> group = dataBaseCore.executeQuery(sql);
            ResultSet dbresult = group.getB();
            while (dbresult.next()) {
                KeyValue kv = new KeyValue();
                for (String col : fields.getKeys()) {
                    kv.add(col, dbresult.getString(col));
                }
                kvlist.add(kv);
            }
            group.getB().close();
            group.getA().getB().close();
            group.getA().getA().close();
        } catch (Exception e) {
            sqlerr(sql, e);
        }
        return kvlist;
    }

    public String dbSelectFirst(String tableName, String fields, KeyValue selConditions) {
        String sql = "SELECT " + fields + " FROM " + tableName + " WHERE "
                + selConditions.toWhereString() + " LIMIT 1";
        try {
            DataBaseCore.Group<DataBaseCore.Group<Connection, Statement>, ResultSet> group = dataBaseCore.executeQuery(sql);
            ResultSet dbresult = group.getB();
            String s =null;
            if (dbresult.next()) {
                s = dbresult.getString(fields);
            }
            group.getB().close();
            group.getA().getB().close();
            group.getA().getA().close();
            return s;
        } catch (Exception e) {
            sqlerr(sql, e);
        }
        return null;
    }

    public int dbUpdate(String tabName, KeyValue fields, KeyValue upCondition) {
        String sql = "UPDATE `" + tabName + "` SET " + fields.toUpdateString() + " WHERE "
                + upCondition.toWhereString();
        try {
            return dataBaseCore.executeUpdate(sql);
        } catch (Exception e) {
            sqlerr(sql, e);
        }
        return 0;
    }

    public int dbUpdatebyte(String tabName, String key, byte[] vaule, KeyValue upCondition) throws SQLException {
        PreparedStatement ps = this.dataBaseCore.getConnection().prepareStatement("UPDATE `" + tabName + "` SET `" + key + "`= ? WHERE " + upCondition.toWhereString());
        try {
            ps.setBytes(1, vaule);
            return ps.executeUpdate();
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public DataBaseCore getDataBaseCore() {
        return dataBaseCore;
    }

    public boolean isValueExists(String tableName, KeyValue fields, KeyValue selCondition) {
        String sql = "SELECT " + fields.toKeys() + " FROM `" + tableName + "`"
                + (selCondition == null ? "" : " WHERE " + selCondition.toWhereString());
        DataBaseCore.Group<DataBaseCore.Group<Connection, Statement>, ResultSet> group = null;
        try {
            group = dataBaseCore.executeQuery(sql);
            ResultSet dbresult = group.getB();
            return dbresult.next();
        } catch (Exception e) {
            this.sqlerr(sql, e);
            return false;
        } finally {
            if (group != null) {
                try {
                    if (group.getB() != null) {
                        group.getB().close();
                    }
                    if (group.getA() != null && group.getA().getB() != null) {
                        group.getA().getB().close();
                    }
                    if (group.getA() != null && group.getA().getA() != null) {
                        group.getA().getA().close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    public boolean isFieldExists(String tableName, KeyValue fields) {
        try {
            DatabaseMetaData dbm = this.dataBaseCore.getConnection().getMetaData();
            ResultSet tables = dbm.getTables(null, null, tableName, null);
            if (tables.next()) {
                ResultSet f = dbm.getColumns(null, null, tableName, fields.getKeys()[0]);
                return f.next();
            }
        }
        catch (SQLException e) {
            this.sqlerr("判断 表名:" + tableName + " 字段名:" + fields.getKeys()[0] + " 是否存在时出错!", e);
        }
        return false;
    }


    public boolean isTableExists(String tableName) {
        try {
            Connection connection = dataBaseCore.getConnection();
            DatabaseMetaData dbm = connection.getMetaData();
            ResultSet tables = dbm.getTables(null, null, tableName, null);
            boolean next = tables.next();
            connection.close();
            return next;
        } catch (SQLException e) {
            sqlerr("判断 表名:" + tableName + " 是否存在时出错!", e);
        }
        return false;
    }

    public void sqlerr(String sql, Exception e) {
        System.out.println("数据库操作出错: " + e.getMessage());
        System.out.println("SQL查询语句: " + sql);
    }
}
