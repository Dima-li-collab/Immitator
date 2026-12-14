package com.student;

public interface ICpu {
    void exec(Command c); // процессор исполняет ровно одну инструкцию
    void register(String name, IInstruction instr); // добавить инструкцию
    public void red_button();
    public int getMem(int addres);
    public int getReg(String reg);
    public String getlast_print();
}
//сокрытие деталей реализации, разделение задачи, уменьшение связности
//интерфейсы