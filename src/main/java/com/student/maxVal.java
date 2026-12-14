package com.student;

public class maxVal implements IInstruction{
    @Override
    public void execute(Cpu cpu, Command cmd){
        int maxi = cpu.getReg("a");
        if(cpu.getReg("b") > maxi){
            maxi = cpu.getReg("b");
        }
        if(cpu.getReg("c") > maxi){
            maxi = cpu.getReg("c");
        }
        if(cpu.getReg("d") > maxi){
            maxi = cpu.getReg("d");
        }
        cpu.setReg("a", maxi);
    }
}
