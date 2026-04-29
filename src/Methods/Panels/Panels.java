package Methods.Panels;

import JDBC.Database;
import Methods.Record.RecordsMethods;
import Methods.Resource.ResourceMethods;

import static Main.DefaultInitialization.*;
import static Methods.ModelMethods.InputCheck;
import static Methods.ModelMethods.*;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class Panels {

    /**
     * 用户面板
     */
    public static void UserPanel() {
        while (true) {
            System.out.println("1.登录账号(已有账号) 2.注册账号 3.退出用户界面回到上一级");
            int choice = InputCheck();
            if (choice == 3) {
                break;
            }
            switch (choice) {
                case MENU_ONE:
                    if (modelMethods.login("User")) {
                            System.out.println("你的信息如下:[输入show展示可用资源(输入其它字符退出)]");
                            showInformation("User");
                        while (true) {
                            if (scanner.next().equals("show")) {
                                Database.show("resource",0);
                            } else {
                                System.out.println("退出成功");
                                return;
                            }
                        }
                    }
                    break;
                case MENU_TWO:
                    modelMethods.register();
                    break;
                default:
                    System.out.println("输入错误,请退出重试");
                    break;
            }
        }
    }

    /**
     * 资源管理者选面板
     */
    public static void ResourceManagerPanel() {
        ResourceMethods resourceMethods = new ResourceMethods();
        while (true) {
            System.out.println("==========Hello ResourceManager===============");
            System.out.println("请选择你的目的:");
            System.out.println("1.展示资源 2.展示被禁止的资源 3.展示正常访问的资源");
            System.out.println("4.增加资源 5.删除资源 6.修改资源 7.禁止资源被访问");
            System.out.println("8.解除禁止 9.退出账号并回到上一级");
            System.out.println("==============================================");
            int choice = InputCheck();
            switch (choice) {
                case MENU_ONE:
                    resourceMethods.showResource();
                    break;
                case MENU_TWO:
                    resourceMethods.showProhibitedResource();
                    break;
                case MENU_THREE:
                    resourceMethods.showNormalResource();
                    break;
                case MENU_FOUR:
                    resourceMethods.addResource();
                    break;
                case MENU_FIVE:
                    resourceMethods.deleteResource();
                    break;
                case MENU_SIX:
                    resourceMethods.updateResource();
                    break;
                case MENU_SEVEN:
                    resourceMethods.prohibitResource();
                    break;
                case MENU_EIGHT:
                    resourceMethods.liftProhibitResource();
                    break;
                case MENU_NINE:
                    System.out.println("退出成功！");
                    return;
                default:
                    System.out.println("输入错误，请重新输入");
                    break;
            }
        }
    }

    /**
     * 权限管理者面板
     */
    public static void AdminUserPanel() {
        while (true) {
            System.out.println("==============Hello AdminUser================");
            System.out.println("1.展示用户名单 2.展示被禁止的用户 3.展示正常登录的用户 ");
            System.out.println("4.禁止用户登录 5.取消禁止登录 6.退出账号并回到上一级");
            System.out.println("=============================================");
            int choice = InputCheck();
            switch (choice) {
                case MENU_ONE:
                    modelMethods.showUsers();
                    break;
                case MENU_TWO:
                    modelMethods.showProhibitedUsers();
                    break;
                case MENU_THREE:
                    modelMethods.showNormalUsers();
                    break;
                case MENU_FOUR:
                    modelMethods.prohibitUserLogin();
                    break;
                case MENU_FIVE:
                    modelMethods.liftProhibitUserLogin();
                    break;
                case MENU_SIX:
                    System.out.println("退出成功");
                    return;
                default:
                    System.out.println("输入错误，请重新输入");
                    break;
            }
        }
    }

    /**
     * 日志管理者面板
     */
    public static void RecordManager() {
        RecordsMethods recordsMethods = new RecordsMethods();
        while (true){
            System.out.println("========Hello RecordManager========");
            System.out.println("1.展示所有日志(按时间先后展示) ");
            System.out.println("2.删除指定日志(按序号删除)");
            System.out.println("3.删除所有日志(谨慎使用)");
            System.out.println("4.退出账号并回到上一级");
            System.out.println("===================================");
            int choice = InputCheck();
            switch (choice){
                case MENU_ONE:
                    recordsMethods.showRecords();
                    break;
                case MENU_TWO:
                    recordsMethods.deleteRecords();
                    break;
                case MENU_THREE:
                    recordsMethods.clearRecords();
                    break;
                case MENU_FOUR:
                    System.out.println("退出成功");
                    return;
                default:
                    System.out.println("输入错误，请重新输入");
                    break;
            }
        }
    }
}
