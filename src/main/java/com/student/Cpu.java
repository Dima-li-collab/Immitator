package com.student;
import java.util.HashMap;

public class Cpu implements ICpu {
    private int a, b, c, d;
    private int[] mem = new int[1025];
    private HashMap<String, IInstruction> new_comand_list = new HashMap<>();
    private String last_print = "";
    @Override
    public String getlast_print(){
        return last_print;
    }
    @Override
    public void register(String name, IInstruction instruct_new_com){
        new_comand_list.put(name.toLowerCase(), instruct_new_com);
    }
    public int getReg(String reg){
        switch(reg){
            case "a": return a;
            case "b": return b;
            case "c": return c;
            case "d": return d;
            default: throw new IllegalArgumentException("неизвестный регистр: " + reg);
        }
    }
    public void setReg(String reg, int value){
        switch (reg){
            case "a": a = value; break;
            case "b": b = value; break;
            case "c": c = value; break;
            case "d": d = value; break;
            default: throw new IllegalArgumentException("неизвестный регистр: " + reg);
        }
    }
    public int getMem(int addres){
        checkAddres(addres);
        return mem[addres];
    }
    public void setMem(int addres, int value){
        checkAddres(addres);
        mem[addres] = value;
    }
    private void checkAddres(int ad){
        if(ad < 0 || ad >= mem.length){
            throw new IllegalArgumentException("некорректный адрес: " + ad);
        }
    }
    public void checkArgs(Command obj, int need){
        if(obj.getCountArg() != need){
            throw new IllegalArgumentException("команда " + obj.getName() + ": ждал " + need + " фрг., получил " + obj.getCountArg());
        }
    }
    private boolean isNormis(String reg){
        if(reg.equals("a") || reg.equals("b") || reg.equals("c") || reg.equals("d")){
            return true;
        }
        return false;
    }
    private boolean IS_THIS_NUMBER(String znach) {
        if(znach == null) return false;
        try {
            Integer.parseInt(znach);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public void red_button(){
        setReg("a", 0);
        setReg("b", 0);
        setReg("c", 0);
        setReg("d", 0);
        mem = new int[1024];
        last_print = "";
    }
    @Override
    public void exec(Command object_comm){
        switch (object_comm.getName()){
            case "ld":{
                checkArgs(object_comm, 2);
                String reg = object_comm.getArg(0);
                if(!isNormis(reg)){
                    throw  new IllegalArgumentException("неизвестный регистр: " + reg);
                }
                int addres = object_comm.getIntArg(1);
                checkAddres(addres);
                setReg(reg, mem[addres]);
                break;
            }
            case "st":{
                checkArgs(object_comm, 2);
                String reg = object_comm.getArg(0);
                int addres = object_comm.getIntArg(1);
                checkAddres(addres);
                if(!isNormis(reg)){
                    throw  new IllegalArgumentException("неизвестный регистр: " + reg);
                }
                mem[addres] = getReg(reg);
                break;
            }
            case "mv":{
                checkArgs(object_comm, 2);
                String r1 = object_comm.getArg(0);
                String r2 = object_comm.getArg(1);
                if(!isNormis(r1)){
                    throw  new IllegalArgumentException("неизвестный регистр: " + r1);
                }
                if(!isNormis(r2)){
                    throw  new IllegalArgumentException("неизвестный регистр: " + r2);
                }
                setReg(r1, getReg(r2));
                break;
            }
            case "init":{
                checkArgs(object_comm, 2);
                if(!IS_THIS_NUMBER(object_comm.getArg(0))){
                    throw new IllegalArgumentException("init: адрес должен быть числом: " + object_comm.getArg(0));
                }
                if(!IS_THIS_NUMBER(object_comm.getArg(1))){
                    throw new IllegalArgumentException("init: значение должно быть числом: " + object_comm.getArg(1));
                }
                int addres = object_comm.getIntArg(0);
                int value = object_comm.getIntArg(1);
                checkAddres(addres);
                mem[addres] = value;
                break;
            }
            case "print":checkArgs(object_comm, 0); System.out.println(a + " " + b + " " + c + " " + d); last_print = "a =" + a + ", b = " + b + ", c =" + c + ", d= " + d; break;
            case "add": {
                checkArgs(object_comm, 0);
                d = a + b;
                break;
            }
            case "sub": checkArgs(object_comm, 0);  d = a - b; break;
            case "mult": checkArgs(object_comm, 0);  d = a * b; break;
            case "div": {
                checkArgs(object_comm, 0);
                if (b == 0) {
                    throw new ArithmeticException("деление на ноль");
                }
                d = a / b;
                break;
            }
            default: {
                IInstruction instruct_new_com = new_comand_list.get(object_comm.getName());
                if(instruct_new_com == null){
                    throw new IllegalArgumentException("неизвестная команда: " + object_comm.getName());
                }
                instruct_new_com.execute(this, object_comm);
            }
        }

    }
}