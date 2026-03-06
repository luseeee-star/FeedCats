package LSJDemo2;

import LSJDemo2.Cats.Cat;
import LSJDemo2.Cats.CowCat;
import LSJDemo2.Cats.orangeCat;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TestDemo {
    /*1. 标记一只新的哈基米
    2. 查看所有哈基米
    3. 查看所有 野生 哈基米
    4. 查看所有 有主 哈基米
    5. 投喂哈基米
    6. 拉黑某只哈基米
    7. 领养哈基米
    8. 放生哈基米
    9. 退出投喂站*/
    static int foodnum = 0;

    public static void main(String[] args) throws IOException {
        ArrayList<Food> foodlist = new ArrayList<>();
        foodlist.add(new Food("Fish",1));
        foodlist.add(new Food("Carrot",0));
        foodlist.add(new Food("Cucumber",0));
        foodlist.add(new Food("Mungbeans",1));
        //通过反序列化流读取数据
        String filePath = "src\\LSJDemo2\\cats.txt";
        ArrayList<Cat> cats =new ArrayList<>();
        // 判断文件是否存在
        File file = new File(filePath);
        if (file.exists() || file.length() != 0) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
                cats = (ArrayList<Cat>) ois.readObject();
            } catch (Exception e) {
                System.out.println("当前文件中未存放任何猫猫信息");;
            }
        }
        Scanner input = new Scanner(System.in);

        while(true){

            //每次循环前刷新一次猫的id
            int id = 1;
            for (Cat cat1 : cats) {
                cat1.setId(id);
                id++;
            }
            System.out.println("=====哈吉米投喂站=====");
            String title = "1. 标记一只新的哈基米\n" +
                    "2. 查看所有哈基米\n" +
                    "3. 查看所有 野生 哈基米\n" +
                    "4. 查看所有 有主 哈基米\n" +
                    "5. 投喂哈基米\n" +
                    "6. 拉黑某只哈基米\n" +
                    "7. 领养哈基米\n" +
                    "8. 放生哈基米\n" +
                    "9. 退出投喂站";
            System.out.println(title);
            int choice = input.nextInt();
            if(choice==1){
                Cat cat= NoteCat();
                cats.add(cat);

            }else if(choice==2){
                SearchCats(cats);
            }
            else if(choice==3){
                SearchCats(cats,0);
            }else if(choice==4){
                SearchCats(cats,1);
            }else if(choice==5){
                System.out.println("请输入你要投喂的猫的id");
                Scanner choose = new Scanner(System.in);
                int num = choose.nextInt();
                FeedCats(cats,num,foodlist);
            }else if(choice==6){
                System.out.println("请输入你要拉黑的猫的id");
                Scanner choose = new Scanner(System.in);
                int num = choose.nextInt();
                DeleteCats(cats,num);
            }else if(choice==7){
                System.out.println("请输入你要领养的猫的id");
                Scanner choose = new Scanner(System.in);
                int num = choose.nextInt();
                AdoptCats(cats,num);
            }else if(choice==8){
                System.out.println("请输入你要放生的猫的id");
                Scanner choose = new Scanner(System.in);
                int num = choose.nextInt();
                UnAdoptCats(cats,num);
            }else if(choice==9){
                break;
            }
        }
        //直接序列化整个集合
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src\\LSJDemo2\\cats.txt"));
        oos.writeObject(cats);
        oos.close();
        System.out.println("退出成功");

    }
    public static Cat NoteCat(){
        System.out.println("输入猫的品种(仅有橘猫和奶牛猫两种选项)和名字");
        Scanner input = new Scanner(System.in);
        String type = input.nextLine();
        String name = input.nextLine();
        if(type.equals("橘猫")){
            System.out.println("添加成功");
            return new orangeCat(name,0);
        } else if (type.equals("奶牛猫")) {
            System.out.println("添加成功");
            return new CowCat(name,0);
        }
        System.out.println("未正确输入品种或名字");
        return null;
    }
    public static void SearchCats(ArrayList<Cat> cats){
        for (Cat cat : cats) {
            if (cat instanceof orangeCat) {
                System.out.println("一只橘猫 "+cat);
            }else if (cat instanceof CowCat) {
                System.out.println("一只奶牛猫 "+cat);
            }

        }
    }
    public static void SearchCats(ArrayList<Cat> cats,int status){
        for (Cat cat : cats) {
            if(cat.getStatus()==status){
                System.out.println(cat);
            }
        }
    }
    public static void DeleteCats(ArrayList<Cat> cats,int id){
        for (Cat cat : cats) {
            if(cat.getId()==id){
                cats.remove(cat);
            }
        }
    }
    public static void FeedCats(ArrayList<Cat> cats,int id,ArrayList<Food> foodlist){
        for (Cat cat : cats) {
            if(cat.getId()==id){
                if(cat instanceof orangeCat){
                    orangeCat cat1 = (orangeCat) cat;
                    cat1.eat(foodlist.get(foodnum));
                }else if(cat instanceof CowCat){
                    CowCat cat1 = (CowCat) cat;
                    cat1.eat(foodlist.get(foodnum));
                }
                foodnum++;
                if(foodnum == 4){
                    foodnum = 0;
                }
            }
        }
    }
    public static void AdoptCats(ArrayList<Cat> cats,int id){
        for (Cat cat : cats) {
            if(cat.getId()==id){
                if(cat.getStatus() == 0){
                    System.out.println("领养成功！");
                    cat.setStatus(1);
                }else{
                    System.out.println("这只猫已经被别人领养了哦");
                }
            }
        }
    }
    public static void UnAdoptCats(ArrayList<Cat> cats,int id){
        for (Cat cat : cats) {
            if(cat.getId()==id){
                if(cat.getStatus() == 0){
                    System.out.println("这只猫已经被放生了哦");

                }else{
                    System.out.println("放生成功！");
                    cat.setStatus(0);
                }
            }
        }
    }
}
