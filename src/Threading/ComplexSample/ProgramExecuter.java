package Threading.ComplexSample;

import Threading.ComplexSample.Commands.*;

import java.util.ArrayList;
import java.util.concurrent.Callable;

public class ProgramExecuter
{
    private int programCounter = 0;
    private boolean changedProgramCounter = false;
    private final ArrayList<CommandBase> programToExecute = new ArrayList<CommandBase>();

    public void addCommand(CommandBase command){
        programToExecute.add(command);
        command.setExecuter(this);
    }
    public void execute(){
        while(programCounter < programToExecute.size()){
            programToExecute.get(programCounter).run();
            if(changedProgramCounter)
                changedProgramCounter = false;
            else
                programCounter++;
        }
    }
    public void jumpTo(int newProgramCounter) {
        if (newProgramCounter < programToExecute.size()) {
            this.programCounter = newProgramCounter;
            changedProgramCounter = true;
        }
    }
}
