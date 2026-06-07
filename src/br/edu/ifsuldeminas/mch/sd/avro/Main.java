package br.edu.ifsuldeminas.mch.sd.avro;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("-> Iniciando Teste Avro...");

            // Chama o Writer
            Writer.main(args);

            // Chama o Reader
            Reader.main(args);

            System.out.println("-> Teste Avro finalizado com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro durante o teste Avro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}