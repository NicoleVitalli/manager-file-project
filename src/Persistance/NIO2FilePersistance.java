package Persistance;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.nio.file.StandardOpenOption;

import static com.sun.org.apache.xpath.internal.compiler.Token.contains;

public class NIO2FilePersistance extends FilePersistance{

    public NIO2FilePersistance(final String fileName) throws IOException{
        super(fileName,"/managedFiles/NIO2/");
        var path= Paths.get(currentDir + storageDir);
        if(!Files.exists(path)){
            Files.createDirectory(path);
        }
        clearFile();
    }


    @Override
    public String write(final String data) {
        var path=Paths.get( currentDir+ storageDir+fileName);
        try{
            Files.write(path, data.getBytes(), StandardOpenOption.APPEND);
            Files.write(path, System.lineSeparator().getBytes(), StandardOpenOption.APPEND);
        }catch(IOException ex) {
            ex.printStackTrace();
        }
        return data;
    }

    @Override
    public String findAll() {
        var path=Paths.get( currentDir+ storageDir+fileName);
        var content = "";
        try(var lines=Files.lines(path)) {
            content=lines.collect(Collectors.joining(System.lineSeparator()));

        }catch (IOException ex) {
            ex.printStackTrace();
        }
        return content;
    }

    @Override
    public String findBy(String sentence) {
        var content = findAll();
        return Stream.of(content.split(System.lineSeparator()))
                .filter(c -> c.contains(sentence))
                .findFirst()
                .orElse("");
    }

}
