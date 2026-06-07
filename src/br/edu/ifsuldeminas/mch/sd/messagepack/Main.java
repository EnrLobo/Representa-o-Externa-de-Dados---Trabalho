package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        String arquivoTeste = "person.msgpack";

        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2005, Calendar.JANUARY, 12);
            Address address = new Address("Rua do KKJão", 24, "Pobres", "69.666-000", "Machado", "MG");
            Person joaoOriginal = new Person("João Henrique", "123.321.221.21", calendar.getTime(), address);

            System.out.println("--- INICIANDO TESTE MESSAGEPACK ---");

            Writer writer = new Writer();
            writer.serialize(joaoOriginal, arquivoTeste);

            Reader reader = new Reader();
            Person joaoRecuperado = reader.deserialize(arquivoTeste);

            if (joaoRecuperado != null) {
                System.out.println("\n[Sucesso] Objeto recuperado via MessagePack:");
                System.out.println(joaoRecuperado);
                System.out.println(joaoRecuperado.getAddress());
            }

        } catch (Exception e) {
            System.err.println("Erro no fluxo de testes do MessagePack:");
            e.printStackTrace();
        }
    }
}