package com.student;

public class BProgram {
    static  Program m = new Program();
    static ICpu cpu = BCpu.build();
    static Executer exec = new Executer(cpu);
    public static ICpu getCpu() { return cpu; }
    public static Executer getExec() { return exec; }
    public static Program build(){
        return m;
    }

}
