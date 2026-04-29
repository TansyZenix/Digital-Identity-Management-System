package Methods.Resource;

import BasicalClass.Resource;
import JDBC.Database;

import static Main.DefaultInitialization.*;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class ResourceMethods implements Interfaces.SourceMethods {

    /**
     * 显示资源
     */
    public void showResource() {
        Database.show("resource", 2);
    }

    /**
     * 展示已被禁止的资源
     */
    public void showProhibitedResource() {
        Database.show("resource", 1);
    }

    /**
     * 展示未被禁止的资源
     */
    public void showNormalResource() {
        Database.show("resource", 0);
    }

    /**
     * 添加资源
     */
    public void addResource() {
        System.out.print("请输入你想要添加的资源名字:");
        String name = scanner.next();
        System.out.print("请输入你想要添加的资源的价格:");
        String price = scanner.next();
        if (Database.Query("resource", name, 0)) {
            System.out.println("已经存在，无法添加");
        } else {
            if (Database.addData("resource", name, price, "0", null)) {
                note("ResourceManager: ", "添加成功(" + name + ")", date);
                System.out.println("添加成功");
            } else {
                System.out.println("添加失败");
            }
        }
    }

    /**
     * 删除资源
     */
    public void deleteResource() {
        System.out.print("请输入你想要删除的资源名字:");
        String name = scanner.next();
        if (Database.delete("resource", name, 0)) {
            note("ResourceManager: ", "删除成功(" + name + ")", date);
            System.out.println("删除成功！");
        } else {
            System.out.println("删除失败(请检查输入的资源是否存在)");
        }
    }

    /**
     * 更新资源
     */
    public void updateResource() {
        System.out.print("请输入你想要更新的资源名字:");
        String name = scanner.next();
        System.out.print("请输入更新后的名字：");
        String newName = scanner.next();
        System.out.print("请输入更新后的价格：");
        String newPrice = scanner.next();
        try {
            if (Database.update("resource", name, newName, newPrice, 3)) {
                note("ResourceManager: ", "更新成功(" + newName + ")", date);
                System.out.println("修改成功！");
            } else {
                System.out.println("修改失败(请检查输入的资源是否存在)");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println();
        }
    }

    /**
     * 禁止被访问
     */
    public void prohibitResource() {
        System.out.print("请输入需要被禁止的资源名字:");
        String name = scanner.next();
        if (Database.update("resource", name, null, null, 1)) {
            System.out.println("已禁止资源" + name + "被访问");
            note("Resource" + ": " + name, "被禁止访问", date);
        } else {
            System.out.println("操作失败,请检查输入");
        }
    }

    /**
     * 解除禁止
     */
    public void liftProhibitResource() {
        System.out.print("请输入需要被解除禁止的资源名字:");
        String name = scanner.next();
        if (Database.update("resource", name, null, null, 2)) {
            System.out.println("已解除资源" + name + "的访问限制");
            note("Resource" + ": " + name, "的静止访问被解除", date);
        } else {
            System.out.println("操作失败,请检查输入");
        }
    }
}
