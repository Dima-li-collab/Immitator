package com.student;
import java.util.ArrayList;
import java.util.Scanner;

public class MainInput {
    public static void main(String[] args){
        System.out.println("Введите команды, пустая строка или exit - конец ввода");
        Scanner scan = new Scanner(System.in);
        ArrayList<Command> list = new ArrayList<>();
        while(scan.hasNextLine()){
            String line = scan.nextLine();
            if(line.equals("exit") || line.equals("")){
                break;
            }
            list.add(new Command(line));
        }
        int itog_size = list.size();
        Command prog[] = new Command[itog_size];
        for(int i = 0; i < itog_size; i++){
            prog[i] = list.get(i);
        }
        ICpu cpu = BCpu.build();
        // inc <регистр> : регистр = регистр + 1.   Пример ввода: inc a
        cpu.register("inc", new IncCommand());
        // swap <r1> <r2> : обмен значениями регистров.   Пример ввода: swap a b
        cpu.register("swap", new IInstruction() {
            @Override
            public void execute(Cpu c, Command new_comand) {
                c.checkArgs(new_comand, 2);
                int tmp = c.getReg(new_comand.getArg(0));
                c.setReg(new_comand.getArg(0), c.getReg(new_comand.getArg(1)));
                c.setReg(new_comand.getArg(1), tmp);
            }
        });
        Executer exec = new Executer(cpu);
        exec.run(prog);
    }
}