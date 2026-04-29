package Main;

import static Methods.ModelMethods.showInformation;
import static Methods.Panels.Panels.*;
import static Main.DefaultInitialization.modelMethods;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class Models implements Interfaces.Models {

    /**
     * 用户模型
     */
    public void UserModel() {
        UserPanel();
    }

    /**
     * 资源管理模型
     */
    public void ResourceManagerModel() {
        if (modelMethods.login("ResourceManager")) {
            showInformation("ResourceManager");
            ResourceManagerPanel();
        } else {
            System.out.println("登陆失败！请重新输入账号密码");
        }
    }

    /**
     * 管理员模型
     */
    public void AdminModel() {
        if (modelMethods.login("AdminUser")){
            showInformation("AdminUser");
            AdminUserPanel();
        }else {
            System.out.println("登陆失败！请重新输入账号密码");
        }
    }

    /**
     * 日志管理员模型
     */
    public void RecordsModel(){
        if (modelMethods.login("RecordsManager")){
            showInformation("RecordsManager");
            RecordManager();
        }else{
            System.out.println("登陆失败！请重新输入账号密码");
        }
    }
}
