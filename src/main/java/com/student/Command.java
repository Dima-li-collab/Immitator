package com.student;
import java.util.ArrayList;

public class Command {
    private String name;
    private ArrayList<String> args;
    public Command(String line){// из одной строки
        String[] parts = line.trim().split("\\s+"); // строка по пробелам
        this.name = parts[0].toLowerCase();
        this.args = new ArrayList<>(); // пустой список аргументов
        for(int i = 1; i < parts.length; i++){
            this.args.add(parts[i]);
        }
    }
    public Command(String name, String... args){ // ... - не значем сколько аргументов
        this.name = name.toLowerCase();
        this.args = new ArrayList<>(); // пустой список аргументов
        for(String arg : args) {
            this.args.add(arg);
        }
    }
    public String getName() {return name;}
    public  int getCountArg() {return args.size();}
    public  String getArg(int ind) {return args.get(ind);}
    public int getIntArg(int index) { return Integer.parseInt(args.get(index)); }//возвращает аргумент как число
    @Override
    public String toString(){
        String res = name;
        for(String arg : args){
            res = res + " " + arg;
        }
        return res;
    }
}
