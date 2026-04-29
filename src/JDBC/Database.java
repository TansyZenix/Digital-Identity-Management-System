package JDBC;

import BasicalClass.RecordsOfChanges;
import BasicalClass.Resource;
import BasicalClass.User;

import java.sql.*;

import static Main.DefaultInitialization.*;

/**
 * @author 丁莫平
 * @version 1.0
 */
@SuppressWarnings({"all"})
public class Database {
    /**
     * @param type  类型
     * @param info1 username/name
     * @param info2 password/price
     * @param info3 locked/ChangeTime
     * @param info4 email
     * @return
     */
    public static boolean addData(String type, String info1, String info2, String info3, String info4) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        connection = JDBCUtil.createConnection();
        try {
            switch (type) {
                case "user":
                    preparedStatement = connection.prepareStatement("insert into user (username,password,locked,email) values (?,?,?,?)");
                    preparedStatement.setString(1, info1);//username
                    preparedStatement.setString(2, info2);//password
                    preparedStatement.setInt(3, Integer.parseInt(info3));//locked(int)
                    preparedStatement.setString(4, info4);
                    break;
                case "resource":
                    preparedStatement = connection.prepareStatement("insert into resource (name,price,locked) values (?,?,?)");
                    preparedStatement.setString(1, info1);//name
                    preparedStatement.setDouble(2, Double.parseDouble(info2));//price(double)
                    preparedStatement.setInt(3, Integer.parseInt(info3));//locked(int)
                    break;
                case "record":
                    preparedStatement = connection.prepareStatement("insert into record (target,ChangeType,ChangeTime) values (?,?,?)");
                    preparedStatement.setString(1, info1);//target
                    preparedStatement.setString(2, info2);//ChangeType
                    preparedStatement.setString(3, info3);//ChangeTime
                    break;
            }
            int i = preparedStatement.executeUpdate();
            if (i > 0) {
                return true;
            }
        } catch (NumberFormatException e) {
            System.out.println("请输入正确的数字格式！");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.close(preparedStatement, connection);
        }
        return false;
    }

    /**
     * @param type   更新的类型
     * @param info1  username/name
     * @param info2  password/price
     * @param info3  locked(int)
     * @param choice --1:上锁
     *               --2:开锁
     *               --3:修改密码/修改资源
     *               --4:修改邮箱
     * @return
     */
    public static boolean update(String type, String info1, String info2, String info3, int choice) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        connection = JDBCUtil.createConnection();
        try {
            switch (type) {
                case "user":
                    switch (choice) {
                        case MENU_ONE://上锁
                            preparedStatement = connection.prepareStatement("update user set locked=1 where username=?");
                            preparedStatement.setString(1, info1);
                            break;
                        case MENU_TWO:
                            preparedStatement = connection.prepareStatement("update user set locked=0 where username=?");
                            preparedStatement.setString(1, info1);
                            break;
                        case MENU_THREE:
                            preparedStatement = connection.prepareStatement("update user set password=? where username=?");
                            preparedStatement.setString(1, info2);
                            preparedStatement.setString(2, info1);
                            break;
                        case MENU_FOUR:
                            preparedStatement = connection.prepareStatement("update user set email=? where username=?");
                            preparedStatement.setString(1, info3);
                            preparedStatement.setString(2, info1);
                            break;
                    }
                    break;
                case "resource":
                    switch (choice) {
                        case MENU_ONE://lock
                            preparedStatement = connection.prepareStatement("update resource set locked=1 where name=?");
                            preparedStatement.setString(1, info1);
                            break;
                        case MENU_TWO://unlock
                            preparedStatement = connection.prepareStatement("update resource set locked=0 where name=?");
                            preparedStatement.setString(1, info1);
                            break;
                        case MENU_THREE:
                            preparedStatement = connection.prepareStatement("update resource set name=? ,price=? where name=?");
                            preparedStatement.setString(1, info2);
                            preparedStatement.setDouble(2, Double.parseDouble(info3));
                            preparedStatement.setString(3, info1);
                            break;
                    }
                    break;
            }
            int i = preparedStatement.executeUpdate();
            if (i > 0) {
                return true;
            }
        } catch (Exception e) {
//            System.out.println("There are something wrong with this codes");
            throw new RuntimeException("请检查输入格式是否正确!");
        } finally {
            JDBCUtil.close(preparedStatement, connection);
        }
        return false;
    }

    /**
     * @param type  删除类型
     * @param info1 username/name
     * @param index 删除的序号 (index == -1时表示删除所有日志)
     * @return
     */
    public static boolean delete(String type, String info1, int index) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        connection = JDBCUtil.createConnection();
        try {
            switch (type) {
                case "user":
                    preparedStatement = connection.prepareStatement("delete from user where username=?");
                    preparedStatement.setString(1, info1);
                    break;
                case "resource":
                    preparedStatement = connection.prepareStatement("delete from resource where name=?");
                    preparedStatement.setString(1, info1);
                    break;
                case "record":
                    if (index == -1) {
                        preparedStatement = connection.prepareStatement("delete from record");
                        break;
                    }
                    preparedStatement = connection.prepareStatement("delete from record where id=?");
                    preparedStatement.setInt(1, index);
                    break;
            }
            int i = preparedStatement.executeUpdate();
            if (i > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.close(preparedStatement, connection);
        }
        return false;
    }

    /**
     * @param type   查询类型
     * @param info   username/name
     * @param choice 0--仅返回是否存在
     *               1--展示出来
     */
    public static boolean Query(String type, String info, int choice) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        boolean locked = false;
        connection = JDBCUtil.createConnection();
        try {
            switch (type) {
                case "user":
                    preparedStatement = connection.prepareStatement("select * from user where username = ?");
                    preparedStatement.setString(1, info);
                    resultSet = preparedStatement.executeQuery();
                    if (choice == 0) {
                        if (resultSet.next()) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    System.out.println("=============================================================================================");
                    while (resultSet.next()) {
                        if (resultSet.getInt("locked") == 1) {
                            locked = true;
                        }
                        User user = new User(resultSet.getString("username"),
                                resultSet.getString("password"), locked, resultSet.getString("email"));
                        System.out.println(user);
                    }
                    System.out.println("=============================================================================================");
                    break;
                case "resource":
                    preparedStatement = connection.prepareStatement("select * from resource where name=?");
                    preparedStatement.setString(1, info);
                    resultSet = preparedStatement.executeQuery();
                    if (choice == 0) {
                        if (resultSet.next()) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    System.out.println("=============================================================================================");
                    while (resultSet.next()) {
                        if (resultSet.getInt("locked") == 1) {
                            locked = true;
                        }
                        Resource resource = new Resource(resultSet.getString("name"), resultSet.getDouble("price"), locked);
                        System.out.println(resource);
                    }
                    System.out.println("=============================================================================================");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * @param type   查询类型
     * @param choice 0 -- 展示未禁止的
     *               1 -- 展示禁止的
     *               2 -- 展示所有
     */
    public static void show(String type, int choice) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        boolean locked = false;
        connection = JDBCUtil.createConnection();
        try {
            switch (type) {
                case "user":
                    switch (choice) {
                        case 0:
                            preparedStatement = connection.prepareStatement("select * from user where locked=0");
                            break;
                        case 1:
                            preparedStatement = connection.prepareStatement("select * from user where locked=1");
                            break;
                        case 2:
                            preparedStatement = connection.prepareStatement("select * from user");
                            break;
                    }
                    resultSet = preparedStatement.executeQuery();
                    System.out.println("=============================================================================================");
                    while (resultSet.next()) {
                        if (resultSet.getInt("locked") == 1) {
                            locked = true;
                        }
                        User user = new User(resultSet.getString("username"),
                                resultSet.getString("password"), locked, resultSet.getString("email"));
                        System.out.println(user);
                        locked = false;
                    }
                    System.out.println("=============================================================================================");
                    break;
                case "resource":
                    switch (choice) {
                        case 0:
                            preparedStatement = connection.prepareStatement("select * from resource where locked=0");
                            break;
                        case 1:
                            preparedStatement = connection.prepareStatement("select * from resource where locked=1");
                            break;
                        case 2:
                            preparedStatement = connection.prepareStatement("select * from resource");
                    }

                    resultSet = preparedStatement.executeQuery();
                    System.out.println("=============================================================================================");
                    while (resultSet.next()) {
                        if (resultSet.getInt("locked") == 1) {
                            locked = true;
                        }
                        Resource resource = new Resource(resultSet.getString("name"), resultSet.getDouble("price"), locked);
                        System.out.println(resource);
                        locked = false;
                    }
                    System.out.println("=============================================================================================");
                    break;
                case "record":
                    preparedStatement = connection.prepareStatement("select * from record");
                    resultSet = preparedStatement.executeQuery();
                    System.out.println("=============================================================================================");
                    while (resultSet.next()) {
                        RecordsOfChanges record = new RecordsOfChanges(resultSet.getString("target"), resultSet.getString("ChangeType"), resultSet.getString("ChangeTime"));
                        System.out.print(resultSet.getInt("id")+": ");
                        System.out.println(record);
                    }
                    System.out.println("=============================================================================================");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @param type  类型
     * @param info1 username/name/index
     * @param info2 password/price
     * @return
     */
    public static boolean isExist(String type, String info1, String info2) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        connection = JDBCUtil.createConnection();
        try {
            switch (type) {
                case "user":
                    preparedStatement = connection.prepareStatement("select * from user where username=? and password=?");
                    preparedStatement.setString(1, info1);
                    preparedStatement.setString(2, info2);
                    resultSet = preparedStatement.executeQuery();
                    if (resultSet.next()) {
                        if (resultSet.getInt("locked") == 1) {
                            throw new RuntimeException("账号被管理员禁止登录");
                        }
                        return true;
                    }
                    break;
                case "resource":
                    preparedStatement = connection.prepareStatement("select * from resource where name =?");
                    preparedStatement.setString(1, info1);
                    resultSet = preparedStatement.executeQuery();
                    if (resultSet.next()) {
                        return true;
                    }
                    break;
                case "record":
                    preparedStatement = connection.prepareStatement("select * from record where id =?");
                    preparedStatement.setInt(1, Integer.parseInt(info1));
                    resultSet = preparedStatement.executeQuery();
                    if (resultSet.next()) {
                        return true;
                    }
                    break;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
}
