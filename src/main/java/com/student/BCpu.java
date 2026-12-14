package com.student;

public class BCpu {
    static public ICpu build(){
        return new Cpu();
    }
}
//фабрика