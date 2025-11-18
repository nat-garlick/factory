package edu.io;

public abstract class Token {
     int label;
    public Token(int label){
        this.label=label;
    }
    public int getLabel(){
        return this.label;
    }
    

}
