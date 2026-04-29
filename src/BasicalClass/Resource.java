package BasicalClass;

import java.io.Serializable;
import java.util.Objects;

/**
 * @author 丁莫平
 * @version 1.0
 */
public class Resource implements Serializable {
    private static final long serialVersionUID = 77878978973L;
    private String resourceName;
    private double price;
    private boolean isLocked;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    public Resource(String resourceName, double price) {
        this.resourceName = resourceName;
        this.price = price;
        isLocked = false;
    }

    public Resource(String resourceName, double price, boolean isLocked) {
        this.resourceName = resourceName;
        this.price = price;
        this.isLocked = isLocked;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Resource resource = (Resource) o;
        return Double.compare(price, resource.price) == 0 && Objects.equals(resourceName, resource.resourceName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceName, price);
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }
    private String Status(){
        if (isLocked){
            return "禁止访问状态";
        }else {
            return "正常状态";
        }
    }
    @Override
    public String toString() {
        return "资源名字:"+resourceName+" 价格:"+price+" 状态:"+Status();
    }
}
