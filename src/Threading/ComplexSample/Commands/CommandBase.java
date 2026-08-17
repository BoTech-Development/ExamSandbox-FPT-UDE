package Threading.ComplexSample.Commands;

import Threading.ComplexSample.ProgramExecuter;

import java.util.concurrent.Callable;

public abstract class CommandBase implements Runnable
{
    protected ProgramExecuter executer;
    public CommandBase(){

    }
    public void setExecuter(ProgramExecuter executer){
        this.executer = executer;
    }
}
