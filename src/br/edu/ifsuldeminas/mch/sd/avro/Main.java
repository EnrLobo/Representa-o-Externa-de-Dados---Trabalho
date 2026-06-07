package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        String arquivoTeste = "person.avro";

        try {
            Calendar cal = Calendar.getInstance();
            cal.set(2005, Calendar.JANUARY, 12);
            Address address = new Address("Rua do KKJão", 24, "Pobres", "69.666-000", "Machado", "MG");
            Person joaoOriginal = new Person("João Henrique", "123.321.221.21", cal.getTime(), address);

            System.out.println("--- INICIANDO TESTE APACHE AVRO ---");

            Writer writer = new Writer();
            writer.serialize(joaoOriginal, arquivoTeste);

            Reader reader = new Reader();
            Person joaoRecuperado = reader.deserialize(arquivoTeste);

            System.out.println("\n[Sucesso] Objeto recuperado do arquivo binário:");
            System.out.println(joaoRecuperado);

        } catch (Exception e) {
            System.err.println("Erro durante a execução dos testes do Avro:");
            e.printStackTrace();
        }
    }
}