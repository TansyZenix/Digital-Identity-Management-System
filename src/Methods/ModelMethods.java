package Methods;

import BasicalClass.RecordsOfChanges;
import BasicalClass.Resource;
import BasicalClass.User;
import JDBC.Database;

import java.sql.SQLException;
import java.util.List;

import static Main.DefaultInitialization.*;

/**
 * @author 丁莫平
 * @version 1.0
 */
@SuppressWarnings({"all"})
public class ModelMethods implements Interfaces.ModelMethods {
    /**
     * 登录验证
     *
     * @param Identity 身份
     * @return 是否登录成功
     */
    public boolean login(String Identity) {
        System.out.print("请输入你的账号：");
        String tempID = scanner.next();
        Id = tempID;
        System.out.print("请输入你的密码：");
        String tempPwd = scanner.next();
        password = tempPwd;
        switch (Identity) {
            case "User":
                if (UserLoginCheck(tempID, tempPwd)) {
                    note(Identity + ": " + tempID, "登录成功", date);
                    return true;
                } else {
                    note(Identity + ": " + tempID, "登录失败", date);
                    return false;
                }
            case "AdminUser":
                if (tempPwd.equals(AdminUserProperties.getProperty(tempID))) {
                    note(Identity + ": " + tempID, "登录成功", date);
                    return true;
                } else {
                    note(Identity + ": " + tempID, "登录失败", date);
                }
                break;
            case "ResourceManager":
                if (tempPwd.equals(ResourceManagerProperties.getProperty(tempID))) {
                    note(Identity + ": " + tempID, "登录成功", date);
                    return true;
                } else {
                    note(Identity + ": " + tempID, "登录失败", date);
                }
                break;
            case "RecordsManager":
                if (tempPwd.equals(RecordsManagerProperties.getProperty(tempID))) {
                    note(Identity + ": " + tempID, "登录成功", date);
                    return true;
                } else {
                    note(Identity + ": " + tempID, "登录失败", date);
                }
                break;
        }
        System.out.println("验证错误");
        return false;
    }

    /**
     * 用户登录确认
     */
    public boolean UserLoginCheck(String tempId, String tempPwd) {
        if (Database.isExist("user", tempId, tempPwd)) {
            System.out.println("登陆成功");
            return true;
        }
        System.out.println("账号、密码错误或者被管理员禁止登录");
        return false;
    }

    /**
     * 用户注册
     */
    public void register() {
        while (true) {
            System.out.print("账号(长度不能少于6位):");
            String tempId = scanner.next();
            System.out.print("密码(长度不能少于6位且不能是纯数字或者纯字母组合):");
            String tempPwd = scanner.next();
            System.out.print("邮箱(包含@和.并且@在.的前面):");
            String tempEmail = scanner.next();
            try {
                check(tempId, tempPwd, tempEmail);
                if (Database.addData("user", tempId, tempPwd, "0", tempEmail)) {
                    System.out.println("添加成功");
                    note("User:" + tempId, "注册成功", date);
                    break;
                } else {
                    System.out.println("添加失败");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("请重新注册:");
            }
        }
    }

    /**
     * 用户注册合理性检测
     */
    public void check(String id, String password, String email) {
        if (!(id != null && password != null && email != null)) {
            throw new RuntimeException("参数不能为空");
        }
        //校验是否存在重复的账号
        if (RepeatCheck(id)) {
            throw new RuntimeException("账号已存在,无法注册");
        }
        if (!(id.length() >= 6)) {
            throw new RuntimeException("用户名长度不正确");
        }

        if (!(password.length() >= 6 && codeCheck(password))) {
            throw new RuntimeException("密码格式错误");
        }

        //邮箱验证
        int i = email.indexOf('@');
        int j = email.indexOf('.');
        if (!(i > 0 && i < j)) {
            throw new RuntimeException("邮箱格式输入错误");
        }
        System.out.println("注册成功！");
        note("User" + ": " + id, "注册成功", date);
    }

    public boolean RepeatCheck(String id) {
        if (Database.Query("user", id, 0)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean codeCheck(String password) {
        char[] array = password.toCharArray();
        if (containDigit(array) && containLetter(array)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean containDigit(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (Character.isDigit(array[i])) {
                return true;
            }
        }
        return false;
    }

    public boolean containLetter(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (Character.isLetter(array[i])) {
                return true;
            }
        }
        return false;
    }

    /**
     * 显示信息
     */
    public static void showInformation(String Identity) {
        if (Identity.equals("User")) {
            Database.Query("user", Id, 1);
        }
    }


    /**
     * 展示所有用户
     */
    public void showUsers() {
        Database.show("user", 2);
    }

    /**
     * 展示所有被禁止的用户
     */
    public void showProhibitedUsers() {
        Database.show("user", 1);
    }

    /**
     * 展示所有正常的用户
     */
    public void showNormalUsers() {
        Database.show("user", 0);
    }

    /**
     * 禁止用户登录
     */
    public void prohibitUserLogin() {
        System.out.print("请输入你要禁止的用户ID:");
        String tempId = scanner.next();
        if (!Database.Query("user", tempId, 0)) {
            System.out.println("此用户不存在,请重试！");
        } else {
            Database.update("user", tempId, null, null, 1);
            System.out.println("已禁止用户" + tempId + "登录");
            note("User" + ": " + Id, "被禁止登录", date);
        }
    }

    /**
     * 解除登录禁止
     */
    public void liftProhibitUserLogin() {
        System.out.print("请输入你要解除禁止的用户ID:");
        String tempId = scanner.next();
        if (!Database.Query("user", tempId, 0)) {
            System.out.println("此用户不存在,请重试！");
        } else {
            Database.update("user", tempId, null, null, 2);
            System.out.println("已解除已用户" + tempId + "的禁止登录");
            note("User" + ": " + tempId, "解除禁止登录", date);
        }
    }

    /**
     * 输入校验，防止输入非整数引发类型转换异常
     */
    public static int InputCheck() {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.next());
                return choice;
            } catch (NumberFormatException e) {
                System.out.println("必须输入的是一个整数！请重新输入");
            }
        }
    }
}
