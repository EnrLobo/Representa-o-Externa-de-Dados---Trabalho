package br.edu.ifsuldeminas.mch.sd.protobuf;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        String arquivoTeste = "person.protobuf";

        try {
            System.out.println("--- INICIANDO TESTE PROTOCOL BUFFERS ---");

            PersonProtos.Address address = PersonProtos.Address.newBuilder()
                    .setPatio("Rua do KKJão")
                    .setNumber(24)
                    .setNeighborhood("Pobres")
                    .setZipCode("69.666-000")
                    .setCity("Machado")
                    .setState("MG")
                    .build();

            PersonProtos.Person joaoOriginal = PersonProtos.Person.newBuilder()
                    .setName("João Henrique")
                    .setCpf("123.321.221.21")
                    .setBirthDay(1105509000000L) // Timestamp equivalente a 12/01/2005
                    .setAddress(address)
                    .build();

            Writer writer = new Writer();
            writer.serialize(joaoOriginal, arquivoTeste);

            Reader reader = new Reader();
            PersonProtos.Person joaoRecuperado = reader.deserialize(arquivoTeste);

            System.out.println("\n[Sucesso] Dados recuperados via Protobuf:");
            System.out.println("Nome: " + joaoRecuperado.getName());
            System.out.println("CPF: " + joaoRecuperado.getCpf());

            Date dataNascimento = new Date(joaoRecuperado.getBirthDay());
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            System.out.println("Data de Aniversário: " + formato.format(dataNascimento));

            PersonProtos.Address addr = joaoRecuperado.getAddress();
            System.out.println("Endereço: " + addr.getPatio() + ", " + addr.getNumber());
            System.out.println("Bairro: " + addr.getNeighborhood());
            System.out.println("Cidade: " + addr.getCity() + " - " + addr.getState());
            System.out.println("CEP: " + addr.getZipCode());

        } catch (Exception e) {
            System.err.println("Erro no fluxo de testes do Protobuf:");
            e.printStackTrace();
        }
    }
}