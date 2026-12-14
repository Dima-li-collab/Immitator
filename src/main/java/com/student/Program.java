package com.student;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.NoSuchElementException;
public class Program implements Iterable<Command>, MyProgramMethods {
    private ArrayList<Command> prog = new ArrayList<>();
    private ArrayList<IObserver> allViewer = new ArrayList<>();

    public void addViewer(IObserver view){
        allViewer.add(view);
        refresh();
    }

    public void refresh(){
        for(IObserver o: allViewer){
            o.event(this);
        }
    }

    @Override
    public void add(Command val){
        if(val == null){
            throw new IllegalArgumentException("нельзя добавить пустую command");
        }
        prog.add(val);
        refresh();
    }

    @Override
    public void remove_Com(int ind){
        if(ind < 0 || ind >= prog.size()){
            throw new IndexOutOfBoundsException("индекс" + ind + "вне границ(скорость без границ)");
        }
        prog.remove(ind);
        refresh();
    }

    @Override
    public Command getCom(int ind){
        if(ind < 0 || ind >= prog.size()){
            throw new IndexOutOfBoundsException("индекс" + ind + "вне границ(скорость без границ)");
        }
        return prog.get(ind);
    }

    @Override
    public int countCom(){
        return prog.size();
    }

    @Override
    public Iterator<Command> iterator() {
        return new Iterator<Command>() {
            int indCom = 0;
            public Command next(){
                if(!hasNext()){
                    throw new NoSuchElementException("больше элементов для чтения нет");
                }
                return prog.get(indCom++);
            }
            public boolean hasNext(){
                return indCom < prog.size();
            }
        };
    }

    public String BiggerPopularInst(){
        Map<String, Long> counts = prog.stream().
                collect
                        (Collectors.groupingBy
                                (Command::getName,
                                Collectors.counting()));
        return counts.entrySet().stream()
                .max(Map.Entry.comparingByValue()).
                map(entry -> entry.getKey()).
                orElse("Программа пуста как и я");
    }

    public List<Integer> MemoryDiapazon(){
        List<Integer> ans = prog.stream().filter(new Predicate<Command>() {
            @Override
            public boolean test(Command command) {
                return command.getName().equals("init") || command.getName().equals("st") || command.getName().equals("ld");
            }
        }).map(new Function<Command, Integer>() {
            @Override
            public Integer apply(Command com){
                if(com.getName().equals("init")){
                    return com.getIntArg(0);
                }
                return com.getIntArg(1);
            }
        }).sorted().distinct().collect(Collectors.toList());

        return ans;

    }

    public List<Map.Entry<String, Long>> OftenCommandSort(){
        return prog.stream().collect
                (Collectors.groupingBy
                        (Command::getName, Collectors.counting())).
                entrySet().stream().
                sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toList());
    }

    public Map<String, List<Command>> InstructionAndAllObjects(){
        return prog.stream().collect
                (Collectors.groupingBy(Command::getName));
    }

    //a,b,d: ld 0, st 0, mv - 2 варианта 0 1, add, print, sub, mult, div
    //c: ld, st, mv, print
    public List<Command> AllCommandDoSomethihgWithRegister(){
        return prog.stream().filter(new Predicate<Command>() {
            @Override
            public boolean test(Command command) {
                for(int i = 0; i < command.getCountArg(); i++){
                    if(command.getArg(i).equals("a")) return true;
                }
                return (command.getName().equals("add")) ||  (command.getName().equals("print")) ||
                        (command.getName().equals("sub")) ||  (command.getName().equals("mult")) ||
                        (command.getName().equals("div"));
            }
        }).collect(Collectors.toList());
    }
    public void Up(int c1){
        if((c1 - 1) < 0 || c1 >= prog.size()){
            throw new IndexOutOfBoundsException("индекс" + c1 + "вне границ(скорость без границ)");
        }
        Collections.swap(prog, c1, c1 - 1);
        refresh();
    }
    public void Vniz(int c1){
        if(c1 < 0 || (c1 + 1) >= prog.size()){
            throw new IndexOutOfBoundsException("индекс" + c1 + "вне границ(скорость без границ)");
        }
        Collections.swap(prog, c1, c1 + 1);
        refresh();
    }
    //ИНСТРУКЦИИ арифм рабботающие с а
    public List<Command> JustArithm(){
        return prog.stream().filter(new Predicate<Command>() {
            @Override
            public boolean test(Command command) {
                return (command.getName().equals("add")) ||
                        (command.getName().equals("sub")) ||
                        (command.getName().equals("mult")) ||
                        (command.getName().equals("div"));
            }
        }).collect(Collectors.toList());
    }
}
