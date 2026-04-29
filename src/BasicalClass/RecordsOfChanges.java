package BasicalClass;

import java.io.Serializable;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class RecordsOfChanges implements Serializable {
    private static final long serialVersionUID = 24591842342141L;
    private String target;
    private String ChangeType;
    private String ChangeTime;

    public RecordsOfChanges(String target, String changeType, String changeTime) {
        this.target = target;
        ChangeType = changeType;
        ChangeTime = changeTime;
    }

    @Override
    public String toString() {
        return target+" 变化类型:"+ChangeType+" 时间:"+ChangeTime;
    }
}
