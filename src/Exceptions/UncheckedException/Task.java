package Exceptions.UncheckedException;

import Exceptions.CheckedException.InvalidUserInputException;

public class Task
{
    private final Runnable taskToExecute;
    private final String name;
    public Task(Runnable taskToExecute, String name){
        if(taskToExecute == null) throw new NullPointerException();
        this.taskToExecute = taskToExecute;
        this.name = name;
    }
    public String getName() {return name;}
    public void execute(){
        new Thread(taskToExecute).start();
    }

    public static void main(String[] args){
        Task todo = new Task(() -> {
            while(true){
                IO.println("Hello World");
            }
        }, "HelloTask");
        todo.execute();
        Task otherTask = new Task(null, "noName"); // => produces a null pointer exception!!!
    }
}
