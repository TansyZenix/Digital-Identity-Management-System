package Interfaces;

/**
 * @author 丁莫平
 * @version 1.0
 */
public interface ModelMethods {
    //进行每次的登录确认
    boolean login(String Identity);

    //进行用户的登录检查
    boolean UserLoginCheck(String tempId, String tempPwd);

    //用户的注册
    void register();

    //下面是一系列检查方法
    void check(String id, String password, String email);
    boolean RepeatCheck(String id);
    boolean codeCheck(String password);
    boolean containDigit(char[] array);
    boolean containLetter(char[] array);

    //展示用户信息
    void showUsers();

    //下面是权限方面的方法
    void showProhibitedUsers();//展示被禁止登录的用户
    void prohibitUserLogin();//禁止用户登录
    void liftProhibitUserLogin();//解除禁止登录
}
