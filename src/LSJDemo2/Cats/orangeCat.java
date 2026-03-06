package LSJDemo2.Cats;


import LSJDemo2.Food;

public class orangeCat extends Cat {
    public orangeCat(String name, int status) {
        super(name, status);
    }
    @Override
    public void eat(Food food) {
        if(food.getIslike() == 1){
            System.out.println("橘猫 "+this.getName()+"：噢，是"+food.getName()+"，美滋滋");
        }else{
            System.out.println("橘猫 "+this.getName()+"：哈气，一爪子打翻");
        }
    }
}
