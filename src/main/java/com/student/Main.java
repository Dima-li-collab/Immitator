package com.student;

public class Main {
    public static void main() {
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
        Command prog[] = {
                new Command("init 10 20"),
                new Command("init", "11", "25"),
                new Command("init", "12", "5"),
                new Command("ld", "a", "10"),
                new Command("ld", "b", "11"),
                new Command("ld", "c", "12"),
                new Command("add"),
                new Command("print"),
                new Command("mv", "a", "d"),
                new Command("mv", "b", "c"),
                new Command("div"),
                new Command("print"),
                new Command("inc a"),
                new Command("swap a b"),
                new Command("print")
        };
        Executer exec = new Executer(cpu);
        exec.run(prog);
    }
}