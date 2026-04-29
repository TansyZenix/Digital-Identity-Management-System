package Main;

import JDBC.Database;
import Methods.ModelMethods;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class DefaultInitialization {
    public static final int MENU_ONE = 1;
    public static final int MENU_TWO = 2;
    public static final int MENU_THREE = 3;
    public static final int MENU_FOUR = 4;
    public static final int MENU_FIVE = 5;
    public static final int MENU_SIX = 6;
    public static final int MENU_SEVEN = 7;
    public static final int MENU_EIGHT = 8;
    public static final int MENU_NINE = 9;


    /**
     * 地址
     */
    public static String ProjectPath = System.getProperty("user.dir");
    public static String RecordsManagerFilePath = ProjectPath + "\\src\\Properties\\RecordsManager.properties";
    public static String AdminUserFilePath = ProjectPath + "\\src\\Properties\\adminUser.properties";
    public static String ResourceManagerFilePath = ProjectPath + "\\src\\Properties\\ResourceManager.properties";

    /**
     * 临时存储
     */
    public static String Id = null;
    public static String password = null;

    /**
     * Properties
     */
    public static Properties ResourceManagerProperties = new Properties();
    public static Properties AdminUserProperties = new Properties();
    public static Properties RecordsManagerProperties = new Properties();

    /**
     * 必要对象声明
     */
    public static Scanner scanner = new Scanner(System.in);
    public static ModelMethods modelMethods = new ModelMethods();

    /**
     * 时间
     */
    public static LocalDateTime ldt = LocalDateTime.now();
    public static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String date = dtf.format(ldt);
    static {
        LoadProperties();
    }

    private static void LoadProperties() {

        try (BufferedReader br1 = new BufferedReader(new FileReader(RecordsManagerFilePath));
             BufferedReader br2 = new BufferedReader(new FileReader(AdminUserFilePath));
             BufferedReader br3 = new BufferedReader(new FileReader(ResourceManagerFilePath))) {
            if (RecordsManagerFilePath != null && AdminUserFilePath != null && ResourceManagerFilePath != null) {
                RecordsManagerProperties.load(br1);
                AdminUserProperties.load(br2);
                ResourceManagerProperties.load(br3);
            }
        } catch (IOException e) {
            System.err.println("无法加载配置文件");
            e.printStackTrace();
        }
    }

    /**
     *
     * @param target 目标
     * @param type 记录形式
     * @param date 记录时间
     */
    public static void note(String target,String type,String date){
        Database.addData("record",target,type,date,null);
    }

}
