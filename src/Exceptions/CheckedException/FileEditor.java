package Exceptions.CheckedException;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileEditor implements AutoCloseable
{
    private final InputStreamReader fileReader;
    private final OutputStreamWriter fileWriter;
    private FileEditor(OutputStreamWriter fileWriter, InputStreamReader fileReader)
    {
        this.fileWriter = fileWriter;
        this.fileReader = fileReader;
    }

    public void writeText(String text, int line) throws IOException {
        fileWriter.write(text, line, text.length());
    }
    public String readAllText() throws IOException {
        return fileReader.readAllAsString();
    }

    public static FileEditor userSelectedFileEditorFactory() throws InvalidUserInputException, IOException {
        String selectPath = IO.readln();
        if(selectPath.isEmpty())
            throw new InvalidUserInputException("No Path selected!");
        Path path = Paths.get(selectPath);
        OutputStreamWriter fileWriter = new OutputStreamWriter(Files.newOutputStream(path)); // Throws IOException if fails to open
        InputStreamReader fileReader = new InputStreamReader(Files.newInputStream(path));
        return new FileEditor(fileWriter, fileReader);
    }

    @Override
    public void close() {
        try {
            fileWriter.close();
            fileReader.close();
        } catch (IOException ioe) {
            IO.println("Failed to cleanup: " + ioe.getMessage());
        }
    }

    public static void main(String[] args){
        try (FileEditor editor = FileEditor.userSelectedFileEditorFactory()) // Resource Kopf => nur erlaubt für Klassen die Autocloseable sind, sonst fehler
        {
            IO.println(editor.readAllText());
            while(true){
                IO.println("Enter line to edit:");
                int line = Integer.parseInt(IO.readln());
                IO.println("Enter new text:");
                String newText = IO.readln();
                editor.writeText(newText, line);
                IO.println("New text:");
                IO.println(editor.readAllText());
            }
        }
        // Bei einem Fehler wird automatisch die close() methode im FileEditor aufgerufen.
        catch(InvalidUserInputException invalidInputError)
        {
            IO.println("Please enter a valid path!");
        }
        catch (IOException ioError){
            IO.println("An error occurred by opening the file. Does the files exist? " + ioError.getMessage());
        }
    }
}
