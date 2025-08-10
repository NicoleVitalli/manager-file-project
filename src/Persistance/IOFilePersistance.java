package Persistance;

import java.io.*;
import java.sql.Array;
import java.util.ArrayList;
import java.util.stream.Stream;

//Classe IOFilePersistance implementa a interface FilePersistance
public class IOFilePersistance extends FilePersistance{
    //retorna o diretório atual do projeto

    public IOFilePersistance(final String fileName) throws IOException {
        super(fileName,"/managedFiles/IO/");
        //cria o diretório onde os arquivos serão armazenados
        var file=new File(currentDir + storageDir);
        //verifica se o diretório existe, se não existir, cria o diretório, caso nada funcione, lança uma exceção
        if(!file.exists()&& !file.mkdirs()) throw new IOException("Erro ao criar arquivo");
        clearFile();
    }

    @Override
    public String write(String data) {
        //só podemos passar classes que implementam a interface AutoCloseable no parenteses do try (assim não
        // precisamos fechar os recursos manualmente)
        try(
                var fileWriter=new FileWriter(currentDir + storageDir + fileName, true);
                var bufferedWriter=new BufferedWriter(fileWriter);
                var printWriter=new PrintWriter(bufferedWriter)
        ){

            printWriter.println(data);

        }catch (IOException ex){
            ex.printStackTrace();
        }
        return data;
        /*
            BufferedWriter: armazena temporariamente os dados em memória antes de gravar no arquivo, tornando a escrita
            mais eficiente, pois reduz o número de acessos ao disco.
            PrintWriter: fornece métodos práticos para escrever texto formatado em arquivos ou outros fluxos de saída
         */
    }




    @Override
    public String findAll() {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(currentDir + storageDir + fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }

    @Override
    public String findBy(final String sentence) {
        String found="";
        try(var reader=new BufferedReader(new FileReader(currentDir + storageDir + fileName))){
            String line=reader.readLine();
            while (line != null) {
                if ((line.contains(sentence))) {
                    found = line;
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return found;
    }


}
