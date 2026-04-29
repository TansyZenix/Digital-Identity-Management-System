package Main;

import static Main.DefaultInitialization.*;
import static Methods.ModelMethods.InputCheck;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class MainPanel {
    public static void startClient() {
        int choice = 0;
        Models models = new Models();
        while (true){
            try {
                System.out.println("请输入想要进入的模式：");
                System.out.println("1.用户模式 2.权限管理者模式 3.资源管理者模式 4.日志管理者模式 5.退出系统");
                choice = InputCheck();
                if (choice == MENU_ONE){
                    models.UserModel();
                } else if (choice == MENU_TWO) {
                    models.AdminModel();
                } else if (choice == MENU_THREE) {
                    models.ResourceManagerModel();
                } else if (choice == MENU_FOUR) {
                    models.RecordsModel();
                } else if (choice == MENU_FIVE) {
                    System.out.println("退出成功");
                    break;
                }else {
                    System.out.println();
                    System.out.println("输入有误，请重新输入:");
                    System.out.println();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        scanner.close();
    }
}
