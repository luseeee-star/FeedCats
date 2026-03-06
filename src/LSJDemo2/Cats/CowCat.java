package LSJDemo2.Cats;

import LSJDemo2.Food;

public class CowCat extends Cat {
    public CowCat(String name, int status) {
        super(name, status);
    }
    @Override
    public void eat(Food food) {
        if(food.getIslike() == 1){
            System.out.println("奶牛猫 "+this.getName()+"：噢，I love that，是"+food.getName()+"，大口干饭！");
        }else{
            System.out.println("奶牛猫 "+this.getName()+"：哈气，脊背龙形态");
        }
    }
}
