package br.edu.ifsuldeminas.mch.sd.messagepack;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Teste MessagePack ---");

        System.out.println("\n-> Iniciando a gravação do arquivo...");
        Writer.main(args);

        System.out.println("\n-> Iniciando a leitura do arquivo...");
        Reader.main(args);
    }
}