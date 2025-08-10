package Persistance;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.stream.Stream;

// Interface para persistência de arquivos
public abstract class FilePersistance {
    protected final String currentDir=System.getProperty("user.dir");
    protected  final String storageDir;
    protected  final String fileName;

    public FilePersistance(final String fileName, final String storageDir) {
        this.storageDir=storageDir;
        this.fileName = fileName;
    }

    public abstract String write(final String data);
    public abstract String findAll();
    public abstract String findBy(final String sentence);

    protected  ArrayList<String> toList() {
        var content = findAll();
        return new ArrayList<>(Stream.of(content.split(System.lineSeparator())).toList());
    }
    protected void clearFile() {
        try (FileOutputStream outputStream=new FileOutputStream(currentDir+storageDir+fileName);
        ){
            System.out.printf("Inicializando recursos (%s)\n", currentDir+storageDir+fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
    public boolean remove(final String sentence) {
        var contentList = toList();
        var filteredList = contentList.stream()
                .filter(line -> !line.contains(sentence))
                .toList();

        if (filteredList.size() == contentList.size()) {
            System.out.println("A frase não foi encontrada no arquivo.");
            return false;
        }

        clearFile();
        //ele limpa todo o arquivo e escreve novamente apenas as linhas que não contém a frase
        filteredList.forEach(this::write);
        return true;
    }

    public String replace(String oldSentence, String newSentence) {

        var contentList= toList();
        if(contentList.stream().noneMatch(line -> line.contains(oldSentence))){
            System.out.println("A frase não foi encontrada no arquivo.");
            return "";
        }
        clearFile();
        contentList.stream().map(c -> c.contains(oldSentence) ? newSentence: c).forEach(this::write);
        return newSentence;
    }
}
