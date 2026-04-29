package BasicalClass;

import java.io.Serializable;

/**
 * @author 丁莫平
 * @version 1.0
 */
@SuppressWarnings({"all"})
public class User implements Serializable {
    private static final long serialVersionUID = 7787897243L;
    private String userId;
    private String password;
    private boolean locked;
    private String email;

    public User(String userId, String password,String email) {
        this.userId = userId;
        this.password = password;
        this.email = email;
        this.locked = false;
    }

    public User(String userId, String password, boolean locked, String email) {
        this.userId = userId;
        this.password = password;
        this.locked = locked;
        this.email = email;
    }

    public void resetPassword(String newPassword) {
        this.password = newPassword;
    }

    public void lockAccount() {
        this.locked = true;
    }
    public void unLockAccount() {
        this.locked = false;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "账号:"+userId+" 密码:"+password+" 状态:"+Status()+" 邮箱:"+email;
    }

    private String Status(){
        if (locked){
            return "禁止登录状态";
        }else {
            return "正常状态";
        }
    }
    public boolean isLocked() {
        return locked;
    }
}
