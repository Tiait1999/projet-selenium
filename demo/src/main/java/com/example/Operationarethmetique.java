package com.example;

public class Operationarethmetique {
    int a,b;
    public Operationarethmetique(int a,int b){
        this.a=a;
        this.b=b;
    }
    public int soustractionpositive(){
        if(a>=0 && b>=0){
            if(a<b) return 0;
            else return a-b;
        }
        else{
            throw new RuntimeException();
        }
    }
    
}
