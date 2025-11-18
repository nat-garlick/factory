package edu.io;

public class GoldToken extends Token {
    int amountValue;
    public GoldToken(int label) {
        super(label);
        this.amountValue = label;
    }
        public int amount(){
        return amountValue;
    }  
}
