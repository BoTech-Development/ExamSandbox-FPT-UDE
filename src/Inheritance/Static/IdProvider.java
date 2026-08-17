package Inheritance.Static;

import java.time.LocalDateTime;

public class IdProvider
{
    public static IdProvider INSTANCE = null;

    public static void newInstanceFactory(){
        if(INSTANCE == null){
            INSTANCE = new IdProvider();
        }
    }

    private int currentId = 0;
    private IdProvider(){}

}
