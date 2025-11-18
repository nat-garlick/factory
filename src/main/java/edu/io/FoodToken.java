package edu.io;

public class FoodToken extends Token{
    int amountValue;
    public FoodToken(int label) {
        super(label);
        this.amountValue = label;
    }
    public int amount(){
        return amountValue;
    }    
}
