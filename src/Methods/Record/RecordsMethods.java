package Methods.Record;

import BasicalClass.RecordsOfChanges;
import JDBC.Database;

import java.io.InputStream;

import static Main.DefaultInitialization.*;
import static Methods.ModelMethods.InputCheck;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class RecordsMethods implements Interfaces.RecordMethods{
    /**
     * 记录查看
     */
    public void showRecords (){
        Database.show("record",0);
        }

    /**
     * 记录删除
     */
    public void deleteRecords(){
        System.out.print("请输入你要删除的序号:");
        int choice = InputCheck();
        if (Database.delete("record",null,choice)){
            System.out.println("删除成功！");
        }else{
            System.err.printf("输入不正确！请重试\n");
        }
    }

    /**
     * 一次性删完
     */
    public void clearRecords(){
        System.out.println("请输入 YES 删除全部日志");
        if (scanner.next().equals("YES")){
            Database.delete("record",null,-1);
            System.out.println("删除成功！");
        }else{
            System.out.println("已取消删除全部日志");
        }
    }
}
