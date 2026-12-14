package com.student;

public class Main_LR3 {
    public static void main(String args[]) {
        ICpu cpu = BCpu.build();
        cpu.register("inc", new IncCommand());
        Program prog = new Program();
        prog.add(new Command("init 10 20"));
        prog.add(new Command("init 11 25"));
        prog.add(new Command("ld a 10"));
        prog.add(new Command("ld b 11"));
        prog.add(new Command("add"));
        prog.add(new Command("print"));
        prog.add(new Command("inc a"));
        prog.add(new Command("print"));
        // 20 25 0 45
//        prog.add(new Command("init 10 20"));
//        prog.add(new Command("init", "11", "25"));
//        prog.add(new Command("init", "12", "5"));
//        prog.add(new Command("ld", "a", "10"));
//        prog.add(new Command("ld", "b", "11"));
//        prog.add(new Command("ld", "c", "12"));
//        prog.add(new Command("add"));
//        prog.add(new Command("print"));
//        prog.add(new Command("mv", "a", "d"));
//        prog.add(new Command("mv", "b", "c"));
//        prog.add(new Command("div"));
//        prog.add(new Command("print"));
        for(Command c:prog) System.out.println(c);
        try {
            System.out.println(prog.BiggerPopularInst());
            System.out.println(prog.MemoryDiapazon());
            System.out.println(prog.OftenCommandSort());
            System.out.println(prog.InstructionAndAllObjects());
            System.out.println(prog.AllCommandDoSomethihgWithRegister());
            System.out.println(prog.JustArithm());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        Executer exec = new Executer(cpu);
        exec.run(prog);
    }
}
