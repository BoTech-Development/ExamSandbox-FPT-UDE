package SwitchCase;

public class Main
{
    public static void main(String[] args)
    {
        PrimaryColors defaultColor = PrimaryColors.BLUE;
        IO.println(defaultColor.ordinal()); // Prints the id of the name Blue
        PrimaryColors selectedColor = PrimaryColors.valueOf(IO.readln());
        if(selectedColor == PrimaryColors.CYAN || selectedColor == PrimaryColors.YELLOW || selectedColor == PrimaryColors.MAGENTA)
            IO.println("User selected a mixed color.");
        if(selectedColor == defaultColor)
            IO.println("User selected a default color.");
        IO.println("Selected color: " + selectedColor.name());

        switch (selectedColor){
            case PrimaryColors.RED -> {
                IO.println("User selected a red color.");
            }
            case BLUE -> {
                IO.println("User selected a blue color.");
            }
        }

        String message = switch (selectedColor){
            case RED ->  "User selected a red color.";
            case PrimaryColors.BLUE -> "User selected a blue color.";
            default -> "default";
        };

        String message2 = switch (selectedColor.ordinal()){
            case 1 ->  "User selected a red color.";
            case 2 -> "User selected a blue color.";
            default -> throw new IllegalStateException("Unexpected value: " + selectedColor.ordinal());
        };
    }
}
