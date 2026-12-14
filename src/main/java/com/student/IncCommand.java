package com.student;

public class IncCommand implements IInstruction {
    @Override
    public void execute(Cpu cpu, Command cmd){
        cpu.checkArgs(cmd, 1);
        String reg = cmd.getArg(0);
        cpu.setReg(reg, cpu.getReg(reg) + 1);
    }
}
