package org.example;

import Persistance.FilePersistance;
import Persistance.IOFilePersistance;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        /* A exceção IOException em Java indica erros de entrada e saída (I/O), como falhas ao ler ou
        gravar arquivos, problemas de acesso a streams, ou erros de comunicação com dispositivos externos.
         Ela é usada para sinalizar que ocorreu algum problema durante operações de I/O, permitindo que o
         programa trate essas situações de forma adequada.
         */
        FilePersistance filePersistance = new IOFilePersistance("user.csv");
        //FilePersistance filePersistance = new NIOFilePersistance("user.csv");
        //FilePersistance filePersistance = new NIO2FilePersistance("user.csv");
        Scanner sc=new Scanner(System.in);
        int option=0;
        do{
            System.out.println("----MANIPULAÇÃO DE ARQUIVOS----");
            System.out.println("1 - Escrever linha");
            System.out.println("2 - Remover linha");
            System.out.println("3 - Substituir linha");
            System.out.println("4 - Mostrar conteúdo");
            System.out.println("5 - Buscar linha");
            System.out.println("6 - Sair");
            System.out.println("Digite uma opção: ");
            option=sc.nextInt();
            switch (option){
                case 1 -> {
                    System.out.println("Digite o que deseja escrever: ");
                    sc.nextLine(); // Limpa o buffer do scanner
                    String data = sc.nextLine();
                    filePersistance.write(data);
                }
                case 2 -> {
                    System.out.println("Digite a frase que deseja remover: ");
                    sc.nextLine(); // Limpa o buffer do scanner
                    String sentence = sc.nextLine();
                    filePersistance.remove(sentence);
                }
                case 3 -> {
                    System.out.println("Digite a frase antiga: ");
                    sc.nextLine(); // Limpa o buffer do scanner
                    String oldSentence = sc.nextLine();
                    System.out.println("Digite a nova frase: ");
                    String newSentence = sc.nextLine();
                    filePersistance.replace(oldSentence, newSentence);
                }
                case 4 -> System.out.println(filePersistance.findAll());
                case 5 -> {
                    System.out.println("Digite a frase que deseja buscar: ");
                    sc.nextLine(); // Limpa o buffer do scanner
                    String sentence = sc.nextLine();
                    System.out.println(filePersistance.findBy(sentence));
                }
                case 6 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }
        }while(option!=6);



    }
}