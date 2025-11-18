package edu.io;

public class ShovelToken extends Token{
    int durabilityValue;
    public ShovelToken(int label) {
        super(label);
        this.durabilityValue = label;
    }
        public int durability(){
        return durabilityValue;
    }  
}
