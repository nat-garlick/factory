package edu.io;

public class TokenFactory {
    public  static EmptyToken createEmptyToken(){
        return new EmptyToken(0);
    }

    public  static FoodToken createFoodToken(){
        return new FoodToken(20);
    }

    public static GoldToken createGoldToken(){
        return new GoldToken(15);
    }

    public static ShovelToken createShovelToken(){
        return new ShovelToken(10);
    }

}



