import java.io.IOException;
import java.io.FileWriter;

public class FileWriting {
    public static void main(String[] args) {
        
        //how to write file using java

        

        try(FileWriter writer = new FileWriter("C:\\Users\\megac\\OneDrive\\Desktop\\test.txt")){
            writer.write("I love Razina");
            System.out.println("File has been written");
        }
        catch(IOException e){
            System.out.println("Could not write file");
        }
    }
}
