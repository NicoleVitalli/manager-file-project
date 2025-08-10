package Persistance;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.stream.Stream;

import static com.sun.org.apache.xpath.internal.compiler.Token.contains;

public class NIOFilePersistance extends FilePersistance{

    public NIOFilePersistance(String fileName) throws IOException {
        super(fileName,"/managedFiles/NIO/");
        var file=new File(currentDir + storageDir);
        if(!file.exists()&& !file.mkdirs()) throw new IOException("Erro ao criar arquivo");
        clearFile();
    }

    @Override
    public String write(final String data) {
        /*
            modos do RandomAcessFile:
            -r: apenas leitura
            -rw: leitura e escrita
            -rws: leitura, escrita e
            -rwd:
         */
        try(
                var file=new RandomAccessFile(new File(currentDir+storageDir+fileName),"rw");
        ){
            file.seek(file.length());
            file.writeBytes(data);
            file.writeBytes(System.lineSeparator());
        }catch (IOException ex){
            ex.printStackTrace();
        }
        return data;
    }

    @Override
    public String findAll() {
        var content=new StringBuilder();
        try(
                var file=new RandomAccessFile(new File(currentDir+storageDir+fileName),"r");
                var channel=file.getChannel();
                )
        {
            var buffer= ByteBuffer.allocate(256);
            var bytesReader=channel.read(buffer);
            while(bytesReader!=-1){
                buffer.flip();
                while(buffer.hasRemaining()){
                    //bytesReader lê em bytes, temos que converter para char
                    content.append((char)buffer.get());
                }
                buffer.clear();
                bytesReader=channel.read(buffer);
            }

        }catch (IOException ex){
            ex.printStackTrace();
        }
        return content.toString();
    }

    @Override
    public String findBy(final String sentence) {
        var content=new StringBuilder();
        try(
                var file=new RandomAccessFile(new File(currentDir+storageDir+fileName),"r");
                var channel=file.getChannel();
        )
        {
            var buffer= ByteBuffer.allocate(256);
            var bytesReader=channel.read(buffer);
            while(bytesReader!=-1){
                buffer.flip();
                while(buffer.hasRemaining()){
                    while(!content.toString().endsWith(System.lineSeparator()))
                        content.append((char)buffer.get());
                    if(content.toString().contains(sentence))break;
                    else content.setLength(0);
                    if (!content.isEmpty())break;
                }
                buffer.clear();
                bytesReader=channel.read(buffer);
            }

        }catch (IOException ex){
            ex.printStackTrace();
        }
        return content.toString();
    }


}
