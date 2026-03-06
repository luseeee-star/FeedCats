package LSJDemo2.Cats;

import LSJDemo2.Food;

import java.io.Serializable;

public abstract class Cat implements Serializable {
    private static final long serialVersionUID = -8902839082398032890L;
    private String name;
    private int id = 0;
    private int status;//0为野生，1为有主

    public Cat() {
    }

    public Cat(String name, int status) {
        this.name = name;
        this.status = status;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id1) {
        id = id1;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String toString() {
        return "Cat{name = " + name + ", id = " + id + ", status = " + status + "}";
    }

    public abstract void eat(Food food);
}
