package LSJDemo2;

public class Food {
    private String name;
    private int islike;

    public Food() {
    }

    public Food(String name, int islike) {
        this.name = name;
        this.islike = islike;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return islike
     */
    public int getIslike() {
        return islike;
    }

    /**
     * 设置
     * @param islike
     */
    public void setIslike(int islike) {
        this.islike = islike;
    }

    public String toString() {
        return "Food{name = " + name + ", islike = " + islike + "}";
    }
}
