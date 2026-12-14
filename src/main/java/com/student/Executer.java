package com.student;
// ТЗ: «Процессор исполняет ровно одну инструкцию.
// Множество инструкций исполняет отдельный класс».
// одна итерация цикла = один вызов exec = одна команда = один такт.

public class Executer {
    private ICpu cpu;
    private int nextComInd = 0;
    public int getnextComInd(){
        return nextComInd;
    }
    public void delete(){
        nextComInd = 0;
        cpu.red_button();
    }

    public Executer(ICpu cpu){
        this.cpu = cpu;
    }
    public void run(Command[] prog){
        for(Command c : prog){
            System.out.println(c);
            try {
                cpu.exec(c);
            } catch (Exception ex) {
                System.out.println("ошибка: " + ex.getMessage());
            }
        }
    }
    public void run(Program prog){
        for(Command c : prog){
            try {
                cpu.exec(c);
            } catch (Exception ex) {
                System.out.println("ошибка: " + ex.getMessage());
            }
        }
    }
    public void shag(Program prog){
        if(nextComInd < prog.countCom()){
            cpu.exec(prog.getCom(nextComInd));
            nextComInd++;
        }
    }
}
